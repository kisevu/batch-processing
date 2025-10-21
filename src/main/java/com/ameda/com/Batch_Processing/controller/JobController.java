package com.ameda.com.Batch_Processing.controller;

import com.ameda.com.Batch_Processing.events.events.OrderEvent;
import com.ameda.com.Batch_Processing.events.publisher.OrderPublisher;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobLauncher jobLauncher;
    private final Job jobTrade;
    private final OrderPublisher orderPublisher;
    public JobController(JobLauncher jobLauncher, Job jobTrade,
                         OrderPublisher orderPublisher) {
        this.jobLauncher = jobLauncher;
        this.jobTrade = jobTrade;
        this.orderPublisher = orderPublisher;
    }

    @PostMapping("/import-trade-data")
    public String runJob() {
        try {
            JobParameters params = new JobParametersBuilder()
                    .addLong("time", System.currentTimeMillis())
                    .toJobParameters();

            jobLauncher.run(jobTrade, params);
            return "Job completed successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Job failed: " + e.getMessage();
        }
    }

    @PostMapping("/publish")
    public ResponseEntity<?> publish( @RequestParam String item  ){
        OrderEvent addedOrder = new OrderEvent(item);
        this.orderPublisher.placeOrder(addedOrder);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}
