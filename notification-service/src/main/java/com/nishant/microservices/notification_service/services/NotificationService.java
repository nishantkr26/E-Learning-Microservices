package com.nishant.microservices.notification_service.services;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.nishant.microservices.order.event.OrderPlacedEvent;

import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;


@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final JavaMailSender javaMailSender;
    @KafkaListener(topics="order-placed")
    public void listen(OrderPlacedEvent event) {
        log.info("Received notification for topic : {}", event);
        MimeMessagePreparator messagePreparator = mimeMessage -> {
            MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage);
            messageHelper.setFrom("springshop@gmail.com");
            messageHelper.setTo(event.getEmail());
            messageHelper.setSubject("Order with order number " + event.getOrderNumber() + " has been placed");
            messageHelper.setText("Congratulations! Your order has been placed successfully.");
        };
        try{
            javaMailSender.send(messagePreparator);
            log.info("Notification sent successfully for order number : {}", event.getOrderNumber());   
        }
        catch(MailException ex){
            log.error("Error sending notification for order number : {}", event.getOrderNumber(), ex);
        }

    }
}
