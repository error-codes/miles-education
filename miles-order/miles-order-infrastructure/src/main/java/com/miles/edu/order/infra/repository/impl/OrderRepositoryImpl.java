package com.miles.edu.order.infra.repository.impl;

import com.miles.edu.order.domain.Order;
import com.miles.edu.order.domain.repository.OrderRepository;
import com.miles.edu.order.infra.repository.OrderPO;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author: miles.liu
 * @description:
 */
@Repository
public class OrderRepositoryImpl implements OrderRepository,  {

    @Override
    public List<Order> selectOrders() {
        return List.of();
    }

    @Override
    public OrderPO selectOne(String id, String mobile) {
        return null;
    }
}
