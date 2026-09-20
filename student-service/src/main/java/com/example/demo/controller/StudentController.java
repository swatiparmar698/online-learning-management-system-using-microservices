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

import com.example.demo.dao.StudentRepository;
import com.example.demo.model.Student;

@RequestMapping("/students")
@RestController
public class StudentController {

	private final StudentRepository studentRepository;

	public StudentController(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	// 1. ADD STUDENT
	@PostMapping
	public ResponseEntity<Student> addStudent(@RequestBody Student student) {
		Student savedStudent = studentRepository.save(student);
		return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
	}

	// 2. GET STUDENT BY ID
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudentByID(@PathVariable("id") int id) {
		Student student = studentRepository.findById(id).orElse(null);
		
		if (student == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(student, HttpStatus.OK);
	}

	// 3. GET ALL STUDENTS
	@GetMapping
	public ResponseEntity<List<Student>> getAllStudent() {
		List<Student> list = studentRepository.findAll();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	// 4. UPDATE STUDENT
	@PutMapping("/{id}")
	public ResponseEntity<Student> updateStudent(@RequestBody Student student, @PathVariable("id") int id) {
		Student s = studentRepository.findById(id).orElse(null);
		
		if (s == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		s.setName(student.getName());
		s.setEmail(student.getEmail());
		s.setMobile(student.getMobile());
		
		Student updatedStudent = studentRepository.save(s);
		return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
	}

	// 5. DELETE STUDENT
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable("id") int id) {
		Student s = studentRepository.findById(id).orElse(null);
		
		if (s == null) {
			return new ResponseEntity<>("Student ID not found", HttpStatus.NOT_FOUND);
		}
		
		studentRepository.deleteById(id);
		return new ResponseEntity<>("Student deleted successfully", HttpStatus.OK);
	}
}