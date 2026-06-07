package com.nishant.microservices.order.service;
import com.nishant.microservices.order.repository.OrderReopository;
import com.nishant.microservices.order.client.InventoryClient;
import com.nishant.microservices.order.dto.OrderRequest;
import com.nishant.microservices.order.model.Order;
import java.util.UUID;  
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.core.KafkaTemplate;
import com.nishant.microservices.order.event.OrderPlacedEvent;


@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderReopository orderReopository;
    private final InventoryClient inventoryClient;
    private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;

    public void PlaceOrder(OrderRequest orderRequest) {
        var isProductInStock = inventoryClient.isInStock(orderRequest.skuCode(), orderRequest.quantity());
        if(isProductInStock){
    Order order = new Order();
        order.setOrderNumber(UUID.randomUUID().toString());
        order.setPrice(orderRequest.price());
        order.setQuantity(orderRequest.quantity());
        order.setSkuCode(orderRequest.skuCode());
        orderReopository.save(order);

        //send order placed event to kafka topic

        OrderPlacedEvent orderPlacedEvent = new OrderPlacedEvent(order.getOrderNumber(),orderRequest.userDetails().email());
        log.info("Start Order placed event: {}", orderPlacedEvent);
        kafkaTemplate.send("order-placed", orderPlacedEvent);
        log.info("End Order placed event: {}", orderPlacedEvent);
        }else{
            throw new RuntimeException("Product" + orderRequest.skuCode() + " is not in stock, please try again later.");
        }
    
    }

}