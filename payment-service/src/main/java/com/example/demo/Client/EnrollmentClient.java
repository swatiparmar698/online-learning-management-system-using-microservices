package com.example.demo.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.Enrollmentdto;



@FeignClient(name="Enrollment-Service")
public interface EnrollmentClient {
	
	

@GetMapping("/enrollments/{id}")
public Enrollmentdto  getEnrollmentByID(@PathVariable("id")int id);

}
