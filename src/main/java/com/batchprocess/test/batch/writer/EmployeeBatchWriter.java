package com.batchprocess.test.batch.writer;

import com.batchprocess.test.entity.Employee;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.infrastructure.item.database.JpaItemWriter;
import org.springframework.batch.infrastructure.item.database.builder.JpaItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeBatchWriter {

    @Bean
    public JpaItemWriter<Employee> employeeWriter(EntityManagerFactory emf){
        return new JpaItemWriterBuilder<Employee>()
                .entityManagerFactory(emf)
                .build();
    }
}
