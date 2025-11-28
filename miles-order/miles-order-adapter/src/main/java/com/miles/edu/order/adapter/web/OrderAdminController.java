package com.miles.edu.order.adapter.web;

import com.miles.edu.order.api.dto.query.OrderDetailQuery;
import com.miles.edu.order.api.dto.query.OrderPageQuery;
import com.miles.edu.order.api.dto.view.OrderCO;
import com.miles.edu.order.api.dto.view.OrderDetailCO;
import com.miles.edu.order.api.query.OrderDetailQueryExecutor;
import com.miles.edu.order.api.query.OrderPageQueryExecutor;
import com.miles.edu.common.response.Pages;
import com.miles.edu.common.response.Response;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: miles.liu
 * @description:
 */
@RestController("/order")
public class OrderAdminController {


    @Resource
    private OrderPageQueryExecutor pageQueryExecutor;

    @Resource
    private OrderDetailQueryExecutor detailQueryExecutor;

    @GetMapping("/list")
    public Response<Pages<OrderCO>> list(@RequestBody OrderPageQuery query) {
        return Response.success();
    }

    @GetMapping("/detail")
    public Response<OrderDetailCO> detail(@RequestBody OrderDetailQuery query) {
        return Response.success(detailQueryExecutor.execute(query));
    }
}
