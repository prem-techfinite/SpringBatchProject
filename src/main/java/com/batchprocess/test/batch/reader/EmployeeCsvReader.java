package com.batchprocess.test.batch.reader;

import com.batchprocess.test.service.DTOs.EmployeeDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.infrastructure.item.file.mapping.DefaultLineMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;

@Configuration
public class EmployeeCsvReader {

    @Bean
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
