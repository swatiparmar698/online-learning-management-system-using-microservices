package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dao.CourseRepository;
import com.example.demo.model.Course;

@RequestMapping("/courses")
@RestController
public class CourseController {

	private final CourseRepository courseRepository;

	public CourseController(CourseRepository courseRepository) {
		this.courseRepository = courseRepository;
	}

	// 1. ADD COURSE
	@PostMapping
	public ResponseEntity<Course> addCourse(@RequestBody Course course) {
		Course savedCourse = courseRepository.save(course);
		return new ResponseEntity<>(savedCourse, HttpStatus.CREATED);
	}

	// 2. GET COURSE BY ID
	@GetMapping("/{id}")
	public ResponseEntity<Course> getCourseByID(@PathVariable("id") int id) {
		Course course = courseRepository.findById(id).orElse(null);

		if (course == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(course, HttpStatus.OK);
	}

	// 3. GET ALL COURSES
	@GetMapping
	public ResponseEntity<List<Course>> getAllCourse() {
		List<Course> list = courseRepository.findAll();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	// 4. UPDATE COURSE
	@PutMapping("/{id}")
	public ResponseEntity<Course> updateCourse(@RequestBody Course course, @PathVariable("id") int id) {
		Course c = courseRepository.findById(id).orElse(null);

		if (c == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		c.setCoursename(course.getCoursename());
		c.setDuration(course.getDuration());
		c.setFee(course.getFee());

		Course updatedCourse = courseRepository.save(c);
		return new ResponseEntity<>(updatedCourse, HttpStatus.OK);
	}

	// 5. DELETE COURSE
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCourse(@PathVariable("id") int id) {
		Course c = courseRepository.findById(id).orElse(null);

		if (c == null) {
			return new ResponseEntity<>("Course ID not found", HttpStatus.NOT_FOUND);
		}

		courseRepository.deleteById(id);
		return new ResponseEntity<>("Course deleted successfully", HttpStatus.OK);
	}
}