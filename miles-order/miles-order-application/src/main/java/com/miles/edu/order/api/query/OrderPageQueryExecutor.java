package com.miles.edu.order.api.query;

import com.miles.edu.order.api.assembler.OrderAssembler;
import com.miles.edu.order.api.dto.query.OrderPageQuery;
import com.miles.edu.order.api.dto.view.OrderCO;
import com.miles.edu.common.response.Pages;
import com.miles.edu.order.domain.repository.OrderRepository;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

/**
 * @author: miles.liu
 * @description:
 */
@Component
public class OrderPageQueryExecutor {

    @Resource
    private OrderRepository orderRepository;

    public Pages<OrderCO> execute(OrderPageQuery query) {
        List<OrderPO> orders = orderRepository.selectOrders();
        OrderAssembler.
        return orderRepository.query(query);
    }
}
