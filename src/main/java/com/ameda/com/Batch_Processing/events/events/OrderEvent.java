package com.ameda.com.Batch_Processing.events.events;


import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class OrderEvent {

   private String item;

    public OrderEvent(String item) {
        this.item = item;
    }
}
