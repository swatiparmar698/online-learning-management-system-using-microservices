package com.example.demo.Controller;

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

import com.example.demo.Client.CourseClient;
import com.example.demo.Client.InstructorClient;
import com.example.demo.dao.AssignmentRepository;
import com.example.demo.dto.Coursedto;
import com.example.demo.dto.InstructorDto;
import com.example.demo.model.Assignment;

@RequestMapping("/assignments")
@RestController
public class AssignmentController {

	private final AssignmentRepository assignmentRepository;
	private final CourseClient courseClient;
	private final InstructorClient instructorClient;

	public AssignmentController(AssignmentRepository assignmentRepository, CourseClient courseClient,
			InstructorClient instructorClient) {
		this.assignmentRepository = assignmentRepository;
		this.courseClient = courseClient;
		this.instructorClient = instructorClient;
	}

	// 1. CREATE ASSIGNMENT
	@PostMapping
	public ResponseEntity<String> createAssignment(
			@RequestParam("courseid") int courseid,
			@RequestParam("instructorid") int instructorid,
			@RequestParam("title") String title,
			@RequestParam("description") String description) {

		Coursedto c1 = courseClient.getCourseByID(courseid);
		if (c1 == null) {
			return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);
		}

		InstructorDto i = instructorClient.getInstructorByID(instructorid);
		if (i == null) {
			return new ResponseEntity<>("Instructor not found", HttpStatus.NOT_FOUND);
		}

		Assignment a = new Assignment();
		a.setTitle(title);
		a.setDescription(description);
		a.setCourseid(courseid);
		a.setInstructorid(instructorid);
		a.setDuedate(LocalDate.now());

		assignmentRepository.save(a);
		return new ResponseEntity<>("Assignment created successfully", HttpStatus.CREATED);
	}

	// 2. GET ASSIGNMENT BY ID
	@GetMapping("/{id}")
	public ResponseEntity<Assignment> getAssingnmentByID(@PathVariable("id") int id) {
		Assignment assignment = assignmentRepository.findById(id).orElse(null);

		if (assignment == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(assignment, HttpStatus.OK);
	}

	// 3. GET ALL ASSIGNMENTS
	@GetMapping
	public ResponseEntity<List<Assignment>> getAllAssignment() {
		List<Assignment> list = assignmentRepository.findAll();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	// 4. UPDATE ASSIGNMENT
	@PutMapping("/{id}")
	public ResponseEntity<Assignment> updateAssignment(@RequestBody Assignment assignment, @PathVariable("id") int id) {
		Assignment a = assignmentRepository.findById(id).orElse(null);

		if (a == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		a.setTitle(assignment.getTitle());
		a.setDescription(assignment.getDescription());
		a.setCourseid(assignment.getCourseid());
		a.setInstructorid(assignment.getInstructorid());
		a.setDuedate(assignment.getDuedate());

		Assignment updatedAssignment = assignmentRepository.save(a);
		return new ResponseEntity<>(updatedAssignment, HttpStatus.OK);
	}

	// 5. DELETE ASSIGNMENT
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAssignment(@PathVariable("id") int id) {
		Assignment a = assignmentRepository.findById(id).orElse(null);

		if (a == null) {
			return new ResponseEntity<>("Assignment ID not found", HttpStatus.NOT_FOUND);
		}

		assignmentRepository.deleteById(id);
		return new ResponseEntity<>("Assignment deleted successfully", HttpStatus.OK);
	}
}