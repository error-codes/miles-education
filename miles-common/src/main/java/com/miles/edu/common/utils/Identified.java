package com.miles.edu.common.utils;

/**
 * @author: miles.liu
 * @description: 幂等性接口
 */
public interface Identified {

    /**
     * 获取幂等标识
     * @return 幂等号
     */
    String getIdentifier();
}
