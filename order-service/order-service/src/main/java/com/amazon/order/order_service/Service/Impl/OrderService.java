package com.amazon.order.order_service.Service.Impl;


import com.amazon.order.order_service.Entity.OrderEntity;
import com.amazon.order.order_service.Repository.OrderRepository;
import com.amazon.order.order_service.Service.IOrderService;
import com.amazon.order.order_service.request.OrderRequest;
import org.springframework.beans.factory.annotation.Autowired;

public class OrderService implements IOrderService {


    @Autowired
    public OrderRepository orderRepository;

    @Override
    public int createOrder(OrderRequest orderRequest) {
        OrderEntity entity = new OrderEntity();
        entity.setDescription(orderRequest.getDescription());
        entity.setItemName(orderRequest.getItemName());
        entity.setPrice(orderRequest.getPrice());
        entity.setQty(orderRequest.getQnty());
        entity.setStatus(orderRequest.getStatus());
        OrderEntity orderEntity =orderRepository.save(entity);
        int orderId=orderEntity.getOrderId();
        return orderId;
    }
}
