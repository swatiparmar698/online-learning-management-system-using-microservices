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

import com.example.demo.Client.AssignmentClient;
import com.example.demo.Client.EnrollmentClient;
import com.example.demo.Client.StudentClient;
import com.example.demo.dao.ResultRepository;
import com.example.demo.dto.AssiignmentDto;
import com.example.demo.dto.EnrollmentDto;
import com.example.demo.dto.StudentDto;
import com.example.demo.model.Result;

@RequestMapping("/results")
@RestController
public class ResultController {

	private final ResultRepository resultRepository;
	private final StudentClient studentClient;
	private final AssignmentClient assignmentClient;
	private final EnrollmentClient enrollmentClient;

	public ResultController(ResultRepository resultRepository, StudentClient studentClient,
			AssignmentClient assignmentClient, EnrollmentClient enrollmentClient) {
		this.resultRepository = resultRepository;
		this.studentClient = studentClient;
		this.assignmentClient = assignmentClient;
		this.enrollmentClient = enrollmentClient;
	}

	// 1. CREATE RESULT
	@PostMapping
	public ResponseEntity<String> createResult(@RequestParam("studentid") int studentid,
			@RequestParam("assignmentid") int assignmentid, @RequestParam("enrollmentid") int enrollmentid,
			@RequestParam("grade") String grade, @RequestParam("marks") int marks) {

		StudentDto s = studentClient.getStudentByID(studentid);
		if (s == null) {
			return new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
		}

		AssiignmentDto a = assignmentClient.getAssingnmentByID(assignmentid);
		if (a == null) {
			return new ResponseEntity<>("Assignment not found", HttpStatus.NOT_FOUND);
		}

		EnrollmentDto e = enrollmentClient.getEnrollmentByID(enrollmentid);
		if (e == null) {
			return new ResponseEntity<>("Enrollment not found", HttpStatus.NOT_FOUND);
		}

		Result r = new Result();
		r.setStudentid(studentid);
		r.setAssignmentid(assignmentid);
		r.setEnrollmentid(enrollmentid);
		r.setGrade(grade);
		r.setMarks(marks);
		r.setResultDate(LocalDate.now());

		resultRepository.save(r);
		return new ResponseEntity<>("Result created successfully", HttpStatus.CREATED);
	}

	// 2. GET RESULT BY ID
	@GetMapping("/{id}")
	public ResponseEntity<Result> getResultByID(@PathVariable("id") int id) {
		Result result = resultRepository.findById(id).orElse(null);

		if (result == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(result, HttpStatus.OK);
	}

	// 3. GET ALL RESULTS
	@GetMapping
	public ResponseEntity<List<Result>> getAllResult() {
		List<Result> list = resultRepository.findAll();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	// 4. UPDATE RESULT
	@PutMapping("/{id}")
	public ResponseEntity<Result> updateResult(@RequestBody Result result, @PathVariable("id") int id) {
		Result r = resultRepository.findById(id).orElse(null);

		if (r == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		r.setStudentid(result.getStudentid());
		r.setAssignmentid(result.getAssignmentid());
		r.setEnrollmentid(result.getEnrollmentid());
		r.setGrade(result.getGrade());
		r.setMarks(result.getMarks());
		r.setResultDate(result.getResultDate());

		Result updatedResult = resultRepository.save(r);
		return new ResponseEntity<>(updatedResult, HttpStatus.OK);
	}

	// 5. DELETE RESULT
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteResult(@PathVariable("id") int id) {
		Result r = resultRepository.findById(id).orElse(null);

		if (r == null) {
			return new ResponseEntity<>("Result ID not found", HttpStatus.NOT_FOUND);
		}

		resultRepository.deleteById(id);
		return new ResponseEntity<>("Result deleted successfully", HttpStatus.OK);
	}
}