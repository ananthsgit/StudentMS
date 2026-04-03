package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Main Application Class - Entry point of the Spring Boot application
// @SpringBootApplication annotation enables:
// 1. @Configuration - Marks this class as a source of bean definitions
// 2. @EnableAutoConfiguration - Enables Spring Boot's auto-configuration
// 3. @ComponentScan - Scans for components in com.example package and sub-packages
// This class bootstraps the entire Student Management System
@SpringBootApplication
public class StudentMSApplication {

	// Main method - Application starts here
	// Launches Spring Boot application and initializes:
	// - StudentController.java (Controller Layer)
	// - StudentService.java (Service Layer)
	// - StudentRepository.java (Repository Layer)
	// - Student.java (Entity Layer)
	public static void main(String[] args) {
		SpringApplication.run(StudentMSApplication.class, args);
	}
}
