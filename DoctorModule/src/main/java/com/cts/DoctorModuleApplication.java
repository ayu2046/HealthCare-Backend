package com.cts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.cts.entity.Doctor;
import com.cts.service.DoctorService;


@SpringBootApplication
public class DoctorModuleApplication {
    public static void main(String[] args) {
        SpringApplication.run(DoctorModuleApplication.class, args);
    }
}

