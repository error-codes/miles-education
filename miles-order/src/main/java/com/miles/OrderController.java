package com.miles;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author miles.liu
 * @description: 订单管理
 */
@Validated
@RestController("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderQueryService orderQueryService;
    private final OrderCommandService orderCommandService;

    @GetMapping("/list")
    public Response<PageResponse<OrderDTO>> list(OrderPageQuery query) {

    }

}
