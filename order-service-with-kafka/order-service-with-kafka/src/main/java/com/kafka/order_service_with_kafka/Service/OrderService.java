package com.kafka.order_service_with_kafka.Service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.kafka.order_service_with_kafka.Entity.Orders;
import com.kafka.order_service_with_kafka.Respository.OrderRepository;
import com.kafka.order_service_with_kafka.kafka.Service.KafkaProducer;
import com.kafka.order_service_with_kafka.request.OrderRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
@Service
public class OrderService {
    @Autowired
    KafkaProducer kafkaProducer;
    @Autowired
    private OrderRepository orderRepository;
    public String createOrder(OrderRequest orderRequest){
        /*
        System.out.println("OrderService.createOrder()");
        String message = convertObjToJson(orderRequest);
        System.out.println("JSON message sending to Kafka ::: " +message);

       // for (int i=0;i<100;i++){
            kafkaProducer.producerMessage("order-data",message);
            System.out.println("MESSAGE SENT TO KAFKA :::::");
      //  }
        return "Order Created";
        */
         // with db

        Orders orders = new Orders();
        orders.setItemName(orderRequest.getItemName());
        orders.setDescription(orderRequest.getDescription());
        orders.setStatus(orderRequest.getStatus());
        orderRepository.save(orders);


        String message = convertObjToJson(orderRequest);
         for (int i=0;i<1000;i++) {
             kafkaProducer.producerMessage("order-data", message+i);
             System.out.println("MESSAGE SENT TO KAFKA :::::");
         }

       // kafkaProducer.producerMessage("order-data",message);
        return "Order-created";

    }

    private String convertObjToJson(OrderRequest order){
        ObjectMapper mapper = new ObjectMapper();
        String json = null;
        try {
            json=mapper.writeValueAsString(order);
        } catch (JsonProcessingException e){
            e.printStackTrace();
        }
        return json;
    }

}
