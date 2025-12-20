package com.batchprocess.test.batch.writer;

import com.batchprocess.test.service.DTOs.EmployeeDTO;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.infrastructure.item.file.FlatFileItemWriter;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

@Configuration
public class EmployeeCsvWriterConfig {

    @Bean(name = "employeeCsvWriter")
    @StepScope
    public FlatFileItemWriter<EmployeeDTO> employeeCsvWriter() {

        return new FlatFileItemWriterBuilder<EmployeeDTO>()
                .name("employeeCsvWriter")
                .resource(new FileSystemResource("data/filtered_employee.csv"))
                .delimited()
                .delimiter(",")
                .names(
                        "id",
                        "name",
                        "gender",
                        "start_date",
                        "salary",
                        "bonus",
                        "senior_management",
                        "team",
                        "company"
                )
                .build();
    }
}
