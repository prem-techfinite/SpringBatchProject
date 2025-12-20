package com.batchprocess.test.batch.writer;

import com.batchprocess.test.entity.Employee;
import com.batchprocess.test.service.DTOs.EmployeeDTO;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.context.annotation.Configuration;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.List;

@Configuration
public class EmployeeMultiCsvWriter implements ItemWriter<EmployeeDTO> {

    private static final String OUTPUT_DIR ="data/export";

    @Override
    public void write(Chunk<? extends EmployeeDTO> chunk) throws Exception {

        File dir = new File(OUTPUT_DIR);
        if(!dir.exists()){
            dir.mkdirs();
        }
        for(EmployeeDTO emp : chunk){
            String file_name = OUTPUT_DIR+"/"+emp.getId()+".csv";

            try(BufferedWriter writer = new BufferedWriter(new FileWriter(file_name))) {

                writer.write("id,name,gender,start_date,salary,bonus,senior_management,team,company");
                writer.newLine();

                writer.write(
                        emp.getId() + "," +
                                emp.getName() + "," +
                                emp.getGender() + "," +
                                emp.getStart_date() + "," +
                                emp.getSalary() + "," +
                                emp.getBonus() + "," +
                                emp.getSenior_management() + "," +
                                emp.getTeam() + "," +
                                emp.getCompany()
                );
            }
        }
    }
}
