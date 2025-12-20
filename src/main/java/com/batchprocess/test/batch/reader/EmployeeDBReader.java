package com.batchprocess.test.batch.reader;

import com.batchprocess.test.entity.Employee;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.infrastructure.item.database.JpaPagingItemReader;
import org.springframework.batch.infrastructure.item.database.builder.JpaPagingItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeDBReader {

    @Bean(name = "dbEmployeeReader")
    @StepScope
    public JpaPagingItemReader<Employee> employeeReader(EntityManagerFactory em) {
        return new JpaPagingItemReaderBuilder<Employee>()
                .name("employeeDbReader")
                .entityManagerFactory(em)
                .queryString("""
                        SELECT e FROM Employee e
                                        WHERE e.salary > 50000
                                          AND e.senior_management = true
                        """)
                .pageSize(50)
                .build();
    }
}
