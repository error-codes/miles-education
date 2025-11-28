package com.miles.edu.order.domain.repository;

import com.miles.edu.order.domain.Order;

import java.util.List;

/**
 * @author: miles.liu
 * @description: 订单仓储接口
 */
public interface OrderRepository {

    List<Order> selectOrders();

    Order selectOne(String id, String mobile);
}
