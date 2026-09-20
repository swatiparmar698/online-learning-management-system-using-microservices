package com.example.demo.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.EnrollmentDto;


@FeignClient(name="Enrollment-service")
public interface EnrollmentClient {
	

@GetMapping("/enrollments/{id}")
public EnrollmentDto  getEnrollmentByID(@PathVariable("id")int id);

}
