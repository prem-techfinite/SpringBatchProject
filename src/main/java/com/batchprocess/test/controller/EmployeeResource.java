package com.batchprocess.test.controller;

import com.batchprocess.test.service.EmployeeService;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;


@RestController
@RequestMapping("/api")
public class EmployeeResource {

    private final JobRepository jobRepository;
    private EmployeeService employeeService;

    @Autowired
    JobOperator jobOperator;

    @Autowired
    Job job;

    public EmployeeResource(EmployeeService employeeService, JobRepository jobRepository) {
        this.employeeService = employeeService;
        this.jobRepository = jobRepository;
    }

    @PostMapping("/upload_csv")
    public ResponseEntity<?> process_file(@RequestParam("file") MultipartFile file){
        if(file.isEmpty()){
            return ResponseEntity.badRequest().body("File is empty");
        }

        return ResponseEntity.ok().build();
    }


    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }
}
