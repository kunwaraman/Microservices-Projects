package com.amazon.order.order_service.Controller;

import com.amazon.order.order_service.Service.IOrderService;
import com.amazon.order.order_service.request.OrderRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class OrderController {

    @Autowired
    IOrderService iOrderService;

    @PostMapping("/placeorder")
    public ResponseEntity placeOrder(@RequestBody OrderRequest orderRequest) {

        iOrderService.createOrder(orderRequest);
        return ResponseEntity.ok(HttpStatus.OK);
    }

}
