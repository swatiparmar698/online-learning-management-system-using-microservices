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

import com.example.demo.Client.EnrollmentClient;
import com.example.demo.Client.StudentClient;
import com.example.demo.dao.PaymentRepository;
import com.example.demo.dto.Enrollmentdto;
import com.example.demo.dto.Studentdto;
import com.example.demo.model.Payment;

import jakarta.ws.rs.core.Response.Status;

@RequestMapping("/payments")
@RestController
public class PaymentController {

	private final PaymentRepository paymentRepository;
	private final StudentClient studenClient;
	private final EnrollmentClient enrollmentClient;

	public PaymentController(PaymentRepository paymentRepository, StudentClient studenClient,
			EnrollmentClient enrollmentClient) {
		this.paymentRepository = paymentRepository;
		this.studenClient = studenClient;
		this.enrollmentClient = enrollmentClient;
	}

	// 1. CREATE PAYMENT
	@PostMapping
	public ResponseEntity<String> createPayment(@RequestParam("studentid") int studentid,
			@RequestParam("enrollmentid") int enrollmentid, @RequestParam("amount") int amount) {

		Enrollmentdto e1 = enrollmentClient.getEnrollmentByID(enrollmentid);
		if (e1 == null) {
			return new ResponseEntity<>("Enrollment not found", HttpStatus.NOT_FOUND);
		}

		Studentdto s = studenClient.getStudentByID(studentid);
		if (s == null) {
			return new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
		}

		Payment p = new Payment();
		p.setStudentid(studentid);
		p.setEnrollmentid(enrollmentid);
		p.setAmount(amount);
		p.setPaymentdate(LocalDate.now());
		p.setStatus(Status.ACCEPTED);

		paymentRepository.save(p);
		return new ResponseEntity<>("Payment created successfully", HttpStatus.CREATED);
	}

	// 2. GET PAYMENT BY ID
	@GetMapping("/{id}")
	public ResponseEntity<Payment> getPaymentByID(@PathVariable("id") int id) {
		Payment payment = paymentRepository.findById(id).orElse(null);

		if (payment == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(payment, HttpStatus.OK);
	}

	// 3. GET ALL PAYMENTS
	@GetMapping
	public ResponseEntity<List<Payment>> getAllPayment() {
		List<Payment> list = paymentRepository.findAll();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	// 4. UPDATE PAYMENT
	@PutMapping("/{id}")
	public ResponseEntity<Payment> updatePayment(@RequestBody Payment payment, @PathVariable("id") int id) {
		Payment p = paymentRepository.findById(id).orElse(null);

		if (p == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		p.setStudentid(payment.getStudentid());
		p.setEnrollmentid(payment.getEnrollmentid());
		p.setAmount(payment.getAmount());
		p.setPaymentdate(LocalDate.now());
		p.setStatus(Status.CREATED);

		Payment updatedPayment = paymentRepository.save(p);
		return new ResponseEntity<>(updatedPayment, HttpStatus.OK);
	}

	// 5. DELETE PAYMENT
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deletePayment(@PathVariable("id") int id) {
		Payment p = paymentRepository.findById(id).orElse(null);

		if (p == null) {
			return new ResponseEntity<>("Payment ID not found", HttpStatus.NOT_FOUND);
		}

		paymentRepository.deleteById(id);
		return new ResponseEntity<>("Payment deleted successfully", HttpStatus.OK);
	}
}