package com.example.demo.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.Coursedto;


@FeignClient(name="course-service")
public interface CourseClient {

	@GetMapping("/courses/{id}")
	public Coursedto getCourseByID(@PathVariable("id")int id);
	
	
}
