package com.ameda.com.Batch_Processing.events.listeners;

import com.ameda.com.Batch_Processing.events.events.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OrderListener {

    @EventListener(condition = "#event?.item !=null")
//    @Async
    public void receivedTime(OrderEvent orderEvent){
        log.info(" Received event : {} ", orderEvent.getItem());
    }
}
