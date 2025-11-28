package com.miles.edu.order.api.query;

import com.miles.edu.order.api.assembler.OrderAssembler;
import com.miles.edu.order.api.dto.query.OrderDetailQuery;
import com.miles.edu.order.api.dto.view.OrderDetailCO;
import com.miles.edu.order.domain.Order;
import com.miles.edu.order.domain.repository.OrderRepository;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

/**
 * @author: miles.liu
 * @description:
 */
@Component
public class OrderDetailQueryExecutor {

    @Resource
    private OrderRepository orderRepository;

    public OrderDetailCO execute(OrderDetailQuery query) {
        Order order = orderRepository.selectOne(query.getOrderId(), query.getMobile());
        return OrderAssembler.toOrderDetailCO(order);
    }
}
