package com.example.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.entity.Student;
import com.example.repository.StudentRepository;

// Service Layer - Contains business logic for Student operations
// Connected to: StudentRepository.java (for database operations)
// Used by: StudentController.java (for handling HTTP requests)
@Service
public class StudentService {
	
	// Injecting StudentRepository.java to perform database operations
	@Autowired
	private StudentRepository studentRepository;
	
	// CREATE - Save a new student record to database
	// Called by: StudentController.java saveStudent() method
	public Student saveStudent(Student student) {
		return studentRepository.save(student);
	}
	
	// READ - Get all students with pagination
	// Sorted by standard in descending order (highest to lowest)
	// Called by: StudentController.java listStudents() method
	public Page<Student> getAllStudents(Pageable pageable) {
		return studentRepository.findAll(pageable);
	}
	
	// READ - Get student by ID
	// Called by: StudentController.java showEditForm() method
	public Student getStudentById(Long id) {
		return studentRepository.findById(id).orElse(null);
	}
	
	// READ - Search students by name with pagination
	// Called by: StudentController.java listStudents() method
	public Page<Student> searchStudentsByName(String name, Pageable pageable) {
		return studentRepository.findByStudentNameContainingIgnoreCase(name, pageable);
	}
	
	// READ - Filter students by standard and city
	// Sorted by standard in descending order (highest to lowest)
	// Called by: StudentController.java listStudents() method
	public Page<Student> filterStudents(String standard, String city, Pageable pageable) {
		return studentRepository.findByFilters(standard, city, pageable);
	}
	
	// READ - Get total count of students
	// Called by: StudentController.java for dashboard statistics
	public long getTotalStudents() {
		return studentRepository.count();
	}
	
	// READ - Get all students without pagination
	// Called by: StudentController.java dashboard() method
	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}
	
	// READ - Get count of distinct standards
	// Called by: StudentController.java dashboard() method
	public Long countDistinctStandards() {
		return studentRepository.countDistinctStandards();
	}
	
	// READ - Get count of distinct cities
	// Called by: StudentController.java dashboard() method
	public Long countDistinctCities() {
		return studentRepository.countDistinctCities();
	}
	
	// READ - Get students grouped by standard
	// Called by: StudentController.java dashboard() method
	public List<Object[]> getStudentsByStandard() {
		return studentRepository.getStudentsByStandard();
	}
	
	// READ - Get students grouped by city
	// Called by: StudentController.java dashboard() method
	public List<Object[]> getStudentsByCity() {
		return studentRepository.getStudentsByCity();
	}
	
	// UPDATE - Update existing student record
	// Called by: StudentController.java saveStudent() method
	public Student updateStudent(Student student) {
		return studentRepository.save(student);
	}
	
	// DELETE - Delete student by ID
	// Called by: StudentController.java deleteStudent() method
	public void deleteStudent(Long id) {
		studentRepository.deleteById(id);
	}
}
