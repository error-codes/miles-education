package com.miles.edu.common.utils;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * @author: miles.liu
 * @description: 雪花ID生成器
 * </p>
 * 雪花ID生成器，设计来源于Twitter的SnowFlake算法。
 * <p>
 * Java中的64位长整型结构
 * |-- 1位未使用 --|-- 41位毫秒时间戳 --|-- 12位工作节点ID --|-- 10位序列号 --|
 * <p>
 * 此类中的所有时间戳值均为毫秒级。
 */
public class SnowFlakeGenerator {

    /**
     * 时间戳起始时间 (2020年1月1日 01:01:01 AM)
     */
    private static final long EPOCH = 1577840461000L;

    /**
     * 工作节点ID占用12位
     */
    private static final long WORKER_ID_BITS = 12L;

    /**
     * 序列号占用10位
     */
    private static final long SEQUENCE_BITS = 10L;

    /**
     * 序列号位运算掩码
     */
    private static final long SEQUENCE_MASK = (1L << SEQUENCE_BITS) - 1;

    /**
     * 工作节点ID左移位数
     */
    private static final long WORKER_ID_LEFT_SHIFT_BITS = SEQUENCE_BITS;

    /**
     * 时间戳左移位数
     */
    private static final long TIMESTAMP_LEFT_SHIFT_BITS = WORKER_ID_LEFT_SHIFT_BITS + WORKER_ID_BITS;

    /**
     * 工作节点ID的最大值
     */
    private static final long WORKER_ID_MAX_VALUE = (1L << WORKER_ID_BITS) - 1;

    /**
     * 机器时间可能回退，如果在10毫秒内则等待
     */
    private static final int MAX_TIMESTAMP_BACKWARDS_TO_WAIT = 10;
    private static SnowFlakeGenerator INSTANCE;
    private final long WORKER_ID;
    private long sequence;
    private long lastTimestamp = -1L;

    private SnowFlakeGenerator(long workerId) {
        if (workerId > WORKER_ID_MAX_VALUE || workerId < 1) {
            throw new IllegalArgumentException(String.format("工作节点ID不能大于%d或小于1", WORKER_ID_MAX_VALUE));
        }
        this.WORKER_ID = workerId;
    }

    private synchronized static SnowFlakeGenerator getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new SnowFlakeGenerator(getWorkerId());
        }
        return INSTANCE;
    }

    /**
     * 返回唯一的工作节点ID。
     * 取IP地址的最后12位作为工作节点ID。
     * 这是一个较弱的解决方案：依赖于网络设置，不考虑端口。
     *
     * @return 12位值
     */
    private static long getWorkerId() {
        try {
            String[] ips = InetAddress.getLocalHost().getHostAddress().split("\\.");
            if (ips.length <= 1) {
                //没有联网时无法获取ip,返回1-1000之间的随机数
                return (long) (Math.random() * 1000) + 1;
            }
            // 第三段IP (8位, IP的第17到24位)
            long subnet = Long.parseLong(ips[2]);
            // 第四段IP (8位, IP的第25到32位)
            long machine = Long.parseLong(ips[3]);
            // 子网取最后4位
            return (subnet & 0b00001111) << 8 | machine;
        } catch (UnknownHostException e) {
            throw new IllegalStateException("无法获取工作节点ID。", e);
        }
    }

    public static long newSnowflakeId() {
        return SnowFlakeGenerator.getInstance().getNextId();
    }

    private synchronized long getNextId() {
        long currentTimestamp = getCurrentTimestamp();
        // 如果时钟回退则可能需要等待
        if (tolerateTimestampBackwardsIfNeed(currentTimestamp)) {
            currentTimestamp = getCurrentTimestamp();
        }
        // 如果当前时间戳等于上一次的时间戳，尝试增加序列号
        if (lastTimestamp == currentTimestamp) {
            if (sequenceIncreaseIfReachLimitReset()) {
                currentTimestamp = waitUntilNextTime(currentTimestamp);
            }
        } else {
            // 进入新的时间戳，重置序列号
            sequence = 0L;
        }
        lastTimestamp = currentTimestamp;
        return ((currentTimestamp - EPOCH) << TIMESTAMP_LEFT_SHIFT_BITS)
                | (WORKER_ID << WORKER_ID_LEFT_SHIFT_BITS)
                | sequence;
    }

    private boolean tolerateTimestampBackwardsIfNeed(long curTimestamp) {
        if (lastTimestamp <= curTimestamp) {
            return false;
        }
        long timeDifference = lastTimestamp - curTimestamp;
        if (timeDifference < MAX_TIMESTAMP_BACKWARDS_TO_WAIT) {
            waitUntilNextTime(lastTimestamp);
        } else {
            throw new RuntimeException("机器时钟回退过多");
        }
        return true;
    }

    private boolean sequenceIncreaseIfReachLimitReset() {
        return 0L == (sequence = (sequence + 1) & SEQUENCE_MASK);
    }

    private long waitUntilNextTime(long timestampToContinue) {
        long timestamp;
        do {
            timestamp = getCurrentTimestamp();
        } while (timestamp <= timestampToContinue);
        return timestamp;
    }

    private long getCurrentTimestamp() {
        return System.currentTimeMillis();
    }
}
