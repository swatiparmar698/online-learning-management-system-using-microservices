package com.example.demo.model;


import java.time.LocalDate;

import jakarta.ws.rs.core.Response.Status;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Enrollment {
	@Id@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private int studentid;
	private int courseid;
	private LocalDate enrollmentdate;
	private Status status;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getStudentid() {
		return studentid;
	}
	public void setStudentid(int studentid) {
		this.studentid = studentid;
	}
	public int getCourseid() {
		return courseid;
	}
	public void setCourseid(int courseid) {
		this.courseid = courseid;
	}
	
	public LocalDate getEnrollmentdate() {
		return enrollmentdate;
	}
	public void setEnrollmentdate(LocalDate enrollmentdate) {
		this.enrollmentdate = enrollmentdate;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}


}
