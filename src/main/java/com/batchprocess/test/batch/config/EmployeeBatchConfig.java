package com.batchprocess.test.batch.config;

import com.batchprocess.test.entity.Employee;
import com.batchprocess.test.service.DTOs.EmployeeDTO;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.batch.infrastructure.item.database.JpaItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;


@Configuration
@EnableBatchProcessing
public class EmployeeBatchConfig {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private FlatFileItemReader reader;

    @Autowired
    private ItemProcessor processor;

    @Autowired
    private JpaItemWriter writer;

    @Bean
    public Step employeeStep(
            JobRepository jobRepository,
            PlatformTransactionManager jpaTransactionManager,
            ItemReader<EmployeeDTO> employeeReader,
            ItemProcessor<EmployeeDTO, Employee> employeeProcessor,
            ItemWriter<Employee> employeeWriter
    ) {
        return new StepBuilder("employeeStep", jobRepository)
                .<EmployeeDTO, Employee>chunk(500)
                .reader(employeeReader)
                .processor(employeeProcessor)
                .writer(employeeWriter)
                .transactionManager(jpaTransactionManager)
                .build();
    }

}
