package com.batchprocess.test.batch.config;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeJobConfig {

    @Bean
    public Job employeeJob(
            JobRepository jobRepository,
            @Qualifier("csvToDbStep") Step csvToEmployeeStep,
            @Qualifier("multiCsvStep") Step multiCsvStep) {
        return new JobBuilder("employeeJob", jobRepository)
                .start(csvToEmployeeStep)
                .next(multiCsvStep)
                .build();
    }
}
