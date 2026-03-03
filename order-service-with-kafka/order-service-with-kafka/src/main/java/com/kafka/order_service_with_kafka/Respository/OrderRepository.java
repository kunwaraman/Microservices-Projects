package com.kafka.order_service_with_kafka.Respository;

import com.kafka.order_service_with_kafka.Entity.Orders;
import com.kafka.order_service_with_kafka.request.OrderRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Orders,Long> {


}
