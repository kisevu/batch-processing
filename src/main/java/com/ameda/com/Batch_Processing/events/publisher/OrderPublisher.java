package com.ameda.com.Batch_Processing.events.publisher;

import com.ameda.com.Batch_Processing.events.events.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OrderPublisher {

    private final ApplicationEventPublisher applicationEventPublisher;

    public OrderPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public void placeOrder(OrderEvent orderEvent){
        log.info(" just published {} ",orderEvent);
        this.applicationEventPublisher.publishEvent( orderEvent);
    }
}
