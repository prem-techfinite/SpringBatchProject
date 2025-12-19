package com.batchprocess.test.batch.processor;

import com.batchprocess.test.entity.Employee;
import com.batchprocess.test.service.DTOs.EmployeeDTO;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeBatchProcessor {

    @Bean
    public ItemProcessor<EmployeeDTO, Employee> employeeProcessor(){
        return dto ->{
            if(dto.getName().isEmpty()){
                return null;
            }
            Employee employee = new Employee();
            employee.setName(dto.getName());
            employee.setSalary(dto.getSalary());
            employee.setBonus(dto.getBonus());
            employee.setGender(dto.getGender());
            employee.setSenior_management(dto.getSenior_management());
            employee.setStart_date(dto.getStart_date());
            employee.setTeam(dto.getTeam());
            employee.setCompany("Techfinite Systems");
            return employee;
        };
    }
}
