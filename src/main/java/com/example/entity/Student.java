package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Entity Layer - Represents the Student table in MySQL database
// @Entity annotation marks this class as a JPA entity
// @Table annotation maps this entity to "STUDENT_MANAGEMENT_SYSTEM" table
// Connected to: StudentRepository.java (for CRUD operations)
// Used by: StudentService.java (business logic layer)
@Entity
@Table(name = "STUDENT_MANAGEMENT_SYSTEM")
public class Student {
	
	// Primary Key - Auto-generated unique identifier for each student
	// @Id marks this field as the primary key
	// @GeneratedValue with IDENTITY strategy auto-increments the ID
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long studentId;
	
	// Admission ID - Unique admission number for each student
	// Maps to admissionId column in database
	private String admissionId;
	
	// Student name field - Maps to studentName column in database
	private String studentName;
	
	// Standard/Grade field - Maps to standard column in database
	private String standard;
	
	// City field - Maps to city column in database
	private String city;
	
	// Default constructor - Required by JPA for entity instantiation
	public Student() {
	}
	
	// Parameterized constructor - For creating Student objects with initial values
	public Student(String admissionId, String studentName, String standard, String city) {
		this.admissionId = admissionId;
		this.studentName = studentName;
		this.standard = standard;
		this.city = city;
	}
	
	// Getter for studentId - Returns the unique identifier
	public Long getStudentId() {
		return studentId;
	}
	
	// Setter for studentId - Sets the unique identifier
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	
	// Getter for admissionId - Returns the admission ID
	public String getAdmissionId() {
		return admissionId;
	}
	
	// Setter for admissionId - Sets the admission ID
	public void setAdmissionId(String admissionId) {
		this.admissionId = admissionId;
	}
	
	// Getter for studentName - Returns the student's name
	public String getStudentName() {
		return studentName;
	}
	
	// Setter for studentName - Sets the student's name
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	
	// Getter for standard - Returns the student's grade/class
	public String getStandard() {
		return standard;
	}
	
	// Setter for standard - Sets the student's grade/class
	public void setStandard(String standard) {
		this.standard = standard;
	}
	
	// Getter for city - Returns the student's city
	public String getCity() {
		return city;
	}
	
	// Setter for city - Sets the student's city
	public void setCity(String city) {
		this.city = city;
	}
}
