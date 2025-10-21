package com.ameda.com.Batch_Processing.processor;

import org.springframework.batch.item.ItemProcessor;

import java.util.function.Function;

public class GenericProcessor<T> implements ItemProcessor<T, T> {

    private final Function<T,T> processorLogic;

    public GenericProcessor(Function<T, T> processorLogic) {
        this.processorLogic = processorLogic;
    }

    @Override
    public T process(T item) throws Exception {
        return processorLogic.apply(item);
    }
}
