package com.ameda.com.Batch_Processing.processor;

import com.ameda.com.Batch_Processing.entity.LiteracyLevel;
import org.springframework.context.annotation.Bean;

public class LiteracyProcessor {

    @Bean
    public GenericProcessor<LiteracyLevel> literacyProcessor(){
        return new GenericProcessor<>( item -> item);
    }
}
