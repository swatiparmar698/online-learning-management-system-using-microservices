package com.example.demo.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.StudentDto;



@FeignClient(name="student-service")
public interface StudentClient {
	
	
	@GetMapping("/students/{id}")
	public StudentDto getStudentByID(@PathVariable("id")int id);
	

}
