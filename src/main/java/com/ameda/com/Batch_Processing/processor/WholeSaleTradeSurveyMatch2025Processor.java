package com.ameda.com.Batch_Processing.processor;


import com.ameda.com.Batch_Processing.entity.WholeSaleTradeSurveyMatch2025;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WholeSaleTradeSurveyMatch2025Processor{

    @Bean
    public GenericProcessor<WholeSaleTradeSurveyMatch2025> wholeSaleTradeSurveyMatch2025GenericProcessor(){
        return new GenericProcessor<>(item ->{
            if (item.getStatus() != null ) {
                item.setStatus(item.getStatus().trim().toLowerCase());
            }

            if ( item.getDataValue() < 0 ){
                return null; // skip invalid record
            }

            item.setUnits(item.getUnits() !=null ? item.getUnits().toLowerCase() : "UnKnown");

            return item;
        });
    }
}
