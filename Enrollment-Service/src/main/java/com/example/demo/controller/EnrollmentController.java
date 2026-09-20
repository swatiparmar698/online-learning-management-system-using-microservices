package com.example.demo.controller;

import java.time.LocalDate;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.CourseClient;
import com.example.demo.client.StudentClient;
import com.example.demo.dao.EnrollmentRepository;
import com.example.demo.dto.CourseDto;
import com.example.demo.dto.StudentDto;
import com.example.demo.model.Enrollment;

import jakarta.ws.rs.core.Response.Status;

@RequestMapping("/enrollments")
@RestController
public class EnrollmentController {

	private final EnrollmentRepository enrollmentRepository;
	private final StudentClient studentClient;
	private final CourseClient courseClient;

	public EnrollmentController(EnrollmentRepository enrollmentRepository, StudentClient studentClient,
			CourseClient courseClient) {
		this.enrollmentRepository = enrollmentRepository;
		this.studentClient = studentClient;
		this.courseClient = courseClient;
	}

	// 1. CREATE ENROLLMENT
	@PostMapping
	public ResponseEntity<String> createEnrollment(@RequestParam("studentid") int studentid,
			@RequestParam("courseid") int courseid) {

		StudentDto s = studentClient.getStudentByID(studentid);
		if (s == null) {
			return new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
		}

		CourseDto c = courseClient.getCourseByID(courseid);
		if (c == null) {
			return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);
		}

		Enrollment e = new Enrollment();
		e.setStudentid(studentid);
		e.setCourseid(courseid);
		e.setEnrollmentdate(LocalDate.now());
		e.setStatus(Status.CREATED);

		enrollmentRepository.save(e);
		return new ResponseEntity<>("Enrollment created successfully", HttpStatus.CREATED);
	}

	// 2. GET ENROLLMENT BY ID
	@GetMapping("/{id}")
	public ResponseEntity<Enrollment> getEnrollmentByID(@PathVariable("id") int id) {
		Enrollment enrollment = enrollmentRepository.findById(id).orElse(null);

		if (enrollment == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(enrollment, HttpStatus.OK);
	}

	// 3. GET ALL ENROLLMENTS
	@GetMapping
	public ResponseEntity<List<Enrollment>> getAllEnrollment() {
		List<Enrollment> list = enrollmentRepository.findAll();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	// 4. UPDATE ENROLLMENT
	@PutMapping("/{id}")
	public ResponseEntity<Enrollment> updateEnrollment(@RequestBody Enrollment enrollment,
			@PathVariable("id") int id) {

		Enrollment e = enrollmentRepository.findById(id).orElse(null);

		if (e == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		e.setCourseid(enrollment.getCourseid());
		e.setStudentid(enrollment.getStudentid());
		e.setEnrollmentdate(enrollment.getEnrollmentdate());
		e.setStatus(enrollment.getStatus());

		Enrollment updatedEnrollment = enrollmentRepository.save(e);
		return new ResponseEntity<>(updatedEnrollment, HttpStatus.OK);
	}

	// 5. DELETE ENROLLMENT
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEnrollment(@PathVariable("id") int id) {
		Enrollment e = enrollmentRepository.findById(id).orElse(null);

		if (e == null) {
			return new ResponseEntity<>("Enrollment ID not found", HttpStatus.NOT_FOUND);
		}

		enrollmentRepository.deleteById(id);
		return new ResponseEntity<>("Enrollment deleted successfully", HttpStatus.OK);
	}
}