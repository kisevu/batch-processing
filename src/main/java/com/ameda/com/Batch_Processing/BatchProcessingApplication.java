package com.ameda.com.Batch_Processing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class BatchProcessingApplication {
	public static void main(String[] args) {
		SpringApplication.run(BatchProcessingApplication.class, args);
	}

}
