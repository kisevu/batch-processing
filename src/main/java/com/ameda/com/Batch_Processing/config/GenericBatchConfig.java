package com.ameda.com.Batch_Processing.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class GenericBatchConfig {

    private final PlatformTransactionManager platformTransactionManager;
    private final JobRepository jobRepository;

    public GenericBatchConfig(PlatformTransactionManager platformTransactionManager,
                              JobRepository jobRepository) {
        this.platformTransactionManager = platformTransactionManager;
        this.jobRepository = jobRepository;
    }

    public <T> Step genericStep(
            String stepName,
            ItemReader<T> reader,
            ItemProcessor<T,T> processor,
            ItemWriter<T> writer ) {
        return new StepBuilder(stepName, jobRepository)
                .<T,T> chunk(10,platformTransactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    public <T> Job genericJob(String jobName, Step step ){
        return new JobBuilder(jobName, jobRepository)
                .start(step)
                .build();
    }

//    public TaskExecutor taskExecutor(){
//        var executor = new ThreadPoolTaskExecutor();
//        executor.setCorePoolSize(5);
//        executor.setMaxPoolSize(5);
//        executor.setQueueCapacity(10);
//        executor.setThreadNamePrefix("Thread");
//    }
}
