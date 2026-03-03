package com.amazon.order.order_service.Service;


import com.amazon.order.order_service.request.OrderRequest;
import org.springframework.stereotype.Service;

@Service
public interface IOrderService {

    public int createOrder(OrderRequest orderRequest);
}
