package com.example.demo.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.AssiignmentDto;


@FeignClient(name="Assignment-service")
public interface AssignmentClient {
	
	
@GetMapping("/assignments/{id}")
public AssiignmentDto getAssingnmentByID(@PathVariable("id")int id);

}
