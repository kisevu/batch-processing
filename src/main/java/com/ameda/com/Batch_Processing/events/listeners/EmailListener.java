package com.ameda.com.Batch_Processing.events.listeners;

import com.ameda.com.Batch_Processing.events.events.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class EmailListener {


    @EventListener
//    @Order(2)
    @Async
    public void sendEmail(OrderEvent orderEvent ){
        log.info(" sending email {}", orderEvent.getItem());
    }
}
