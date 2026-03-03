package com.kafka.order_service_with_kafka.Controller;


import com.kafka.order_service_with_kafka.Service.OrderService;
import com.kafka.order_service_with_kafka.request.OrderRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    OrderService orderService;
    @PostMapping("/place")
    public String placeOrder(@RequestBody OrderRequest orderRequest){
        System.out.println("Order controller.placeOrder() :::::::::::");
        String response = orderService.createOrder(orderRequest);
        return response;

    }

}
