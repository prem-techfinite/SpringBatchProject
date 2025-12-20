package com.batchprocess.test.batch.processor;

import com.batchprocess.test.entity.Employee;
import com.batchprocess.test.service.DTOs.EmployeeDTO;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDBProcessor implements ItemProcessor<Employee, EmployeeDTO> {

    @Override
    public @Nullable EmployeeDTO process(Employee item) throws Exception {
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setId(item.getId());
        employeeDTO.setName(item.getName());
        employeeDTO.setGender(item.getGender());
        employeeDTO.setStart_date(item.getStart_date());
        employeeDTO.setSalary(item.getSalary());
        employeeDTO.setBonus(item.getBonus());
        employeeDTO.setSenior_management(item.getSenior_management());
        employeeDTO.setTeam(item.getTeam());
        employeeDTO.setCompany(item.getCompany());
        return employeeDTO;
    }
}
