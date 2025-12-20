package com.batchprocess.test.batch.config;

import com.batchprocess.test.batch.writer.EmployeeMultiCsvWriter;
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
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.core.task.TaskExecutor;
import org.springframework.transaction.PlatformTransactionManager;


@Configuration
@EnableBatchProcessing
public class EmployeeBatchConfig {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private FlatFileItemReader reader;

    @Qualifier("employeeProcessor")
    @Autowired
    private ItemProcessor processor;

    @Autowired
    private JpaItemWriter writer;

    @Bean
    public Step csvToDbStep(
            JobRepository jobRepository,
            PlatformTransactionManager jpaTransactionManager,
            @Qualifier("csvEmployeeReader") ItemReader<EmployeeDTO> employeeReader,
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

    @Bean(name = "dbToCSVStep")
    public Step dbToCSVStep(JobRepository jobRepository,
                            PlatformTransactionManager jpaTransactionManager,
                            @Qualifier("dbEmployeeReader") ItemReader<Employee> dbreader,
                            ItemProcessor<Employee,EmployeeDTO> employeeDTOItemProcessor,
                            @Qualifier("employeeCsvWriter") ItemWriter<EmployeeDTO> employeeCSVItemWriter) {

        return new StepBuilder("employeeCsvToDbStep",jobRepository)
                .<Employee, EmployeeDTO>chunk(50)
                .reader(dbreader)
                .processor(employeeDTOItemProcessor)
                .writer(employeeCSVItemWriter)
                .transactionManager(jpaTransactionManager).build();
    }

    @Bean(name = "multiCsvStep")
    public Step multiCsvStep(
            JobRepository jobRepository,
            PlatformTransactionManager jpaTransactionManager,
            @Qualifier("dbEmployeeReader") ItemReader<Employee> reader,
            ItemProcessor<Employee, EmployeeDTO> processor,
            EmployeeMultiCsvWriter writer,
            AsyncTaskExecutor taskExecutor
    ) {
        return new StepBuilder("multiCsvStep", jobRepository)
                .<Employee, EmployeeDTO>chunk(500)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .taskExecutor(taskExecutor) 
                .transactionManager(jpaTransactionManager)// ✅ async
                .build();
    }

}
