package com.nishant.microservices.order.repository;
import com.nishant.microservices.order.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderReopository extends JpaRepository<Order, Long> {
    
}
