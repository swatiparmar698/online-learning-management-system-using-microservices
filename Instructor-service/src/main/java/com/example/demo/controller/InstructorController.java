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

import com.example.demo.dao.InstructorRepository;
import com.example.demo.model.Instructor;

@RequestMapping("/instructors")
@RestController
public class InstructorController {

	private final InstructorRepository instructorRepository;

	public InstructorController(InstructorRepository instructorRepository) {
		this.instructorRepository = instructorRepository;
	}

	// 1. ADD INSTRUCTOR
	@PostMapping
	public ResponseEntity<Instructor> addInstructor(@RequestBody Instructor instructor) {
		Instructor savedInstructor = instructorRepository.save(instructor);
		return new ResponseEntity<>(savedInstructor, HttpStatus.CREATED);
	}

	// 2. GET INSTRUCTOR BY ID
	@GetMapping("/{id}")
	public ResponseEntity<Instructor> getInstructorByID(@PathVariable("id") int id) {
		Instructor instructor = instructorRepository.findById(id).orElse(null);

		if (instructor == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(instructor, HttpStatus.OK);
	}

	// 3. GET ALL INSTRUCTORS
	@GetMapping
	public ResponseEntity<List<Instructor>> getAllInstructor() {
		List<Instructor> list = instructorRepository.findAll();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	// 4. UPDATE INSTRUCTOR
	@PutMapping("/{id}")
	public ResponseEntity<Instructor> updateInstructor(@RequestBody Instructor instructor, @PathVariable("id") int id) {
		Instructor i = instructorRepository.findById(id).orElse(null);

		if (i == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		i.setName(instructor.getName());
		i.setEmail(instructor.getEmail());
		i.setSpeciliazation(instructor.getSpeciliazation());

		Instructor updatedInstructor = instructorRepository.save(i);
		return new ResponseEntity<>(updatedInstructor, HttpStatus.OK);
	}

	// 5. DELETE INSTRUCTOR
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteInstructor(@PathVariable("id") int id) {
		Instructor i = instructorRepository.findById(id).orElse(null);

		if (i == null) {
			return new ResponseEntity<>("Instructor ID not found", HttpStatus.NOT_FOUND);
		}

		instructorRepository.deleteById(id);
		return new ResponseEntity<>("Instructor deleted successfully", HttpStatus.OK);
	}
}