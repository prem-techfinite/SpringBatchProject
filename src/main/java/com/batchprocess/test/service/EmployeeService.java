package com.batchprocess.test.service;

import com.batchprocess.test.entity.Employee;
import com.batchprocess.test.repository.EmployeeRepository;
import com.batchprocess.test.service.DTOs.EmployeeDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;


    public ResponseEntity<?> addEmployee(MultipartFile file) {

        try {

        }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.ok().build();
    }
}
