package com.miles.edu.order.api.dto.query;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

/**
 * @author: miles.liu
 * @description:
 */
@Value
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class OrderDetailQuery {

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 手机号
     */
    private String mobile;
}
