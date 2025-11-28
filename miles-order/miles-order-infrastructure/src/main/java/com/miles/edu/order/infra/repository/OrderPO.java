package com.miles.edu.order.infra.repository;

import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

/**
 * @author: miles.liu
 * @description:
 */
@TableName("trade_order")
public class OrderPO {

    /**
     * 订单号
     */
    private String orderNo;

    /**
     * 手机号
     */
    private String orderMobile;

    /**
     * 原始订单状态
     */
    private Integer originStatus;

    /**
     * 原始订单状态名称
     */
    private String originStatusName;

    /**
     * 订单名称
     */
    private String orderName;

    /**
     * 渠道
     */
    private Integer channel;

    /**
     * 渠道描述
     */
    private String channelSourceDesc;

    /**
     * 小额通的渠道数据
     */
    private Integer channelAppType;

    private LocalDateTime createOrderTime;

    /**
     * 支付完成时间
     */
    private LocalDateTime paidTime;

    /**
     * 价格
     */
    private Integer price;

    /**
     * 商户单号
     */
    private String merchantNo;

    /**
     * 商品数量
     */
    private Integer goodsCount;

    /**
     * 自定义订单状态
     */
    private Integer customStatus;

    /**
     * 收货手机号
     */
    private String receiveMobile;

    /**
     * 退款时间
     */
    private LocalDateTime refundTime;

    /**
     * 订单类型
     *
     * @see com.huajing.ofa.trading.enums.OrderClassEnum
     */
    private Integer orderClass;

    /**
     * 订单成交来源账号名称
     */
    private String sourceAccountName;

    private String content;

    /**
     * 售后状态
     * {@link com.huajing.ofa.data.enums.order.AfterSalesStatusEnum}
     */
    private Integer afterSalesStatus;

    /**
     * 下单场景
     * 目前仅视频号订单有 {@link com.huajing.ofa.data.enums.order.SPHOrderScene}
     */
    private Integer orderScene;
}
