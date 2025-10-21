package com.ameda.com.Batch_Processing.processor;


import com.ameda.com.Batch_Processing.entity.Economy;
import org.springframework.context.annotation.Bean;


public class EconomyProcessor {

    @Bean
    public GenericProcessor<Economy> economyProcessor(){
        return new GenericProcessor<>( item -> item);
    }
}
