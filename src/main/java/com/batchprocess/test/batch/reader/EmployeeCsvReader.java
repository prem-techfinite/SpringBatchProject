package com.batchprocess.test.batch.reader;

import com.batchprocess.test.service.DTOs.EmployeeDTO;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class EmployeeCsvReader {

    @Bean(name = "csvEmployeeReader")
    @StepScope
    public FlatFileItemReader<EmployeeDTO> employeeReader() {

        return new FlatFileItemReaderBuilder<EmployeeDTO>()
                .name("employeeCSVReader")
                .resource(new ClassPathResource("employees.csv"))
                .linesToSkip(1)
                .delimited()
                .delimiter(",")
                .names(
                        "name",
                        "gender",
                        "start_date",
                        "salary",
                        "bonus",
                        "senior_management",
                        "team"
                )
                .fieldSetMapper(new BeanWrapperFieldSetMapper<>() {
                    {
                        setTargetType(EmployeeDTO.class);
                    }
                })
                .strict(true)
                .build();
    }
}
