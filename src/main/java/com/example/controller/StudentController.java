package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.entity.Student;
import com.example.service.StudentService;

// Controller Layer - Handles HTTP requests and responses
// @Controller annotation marks this as a Spring MVC controller
// @RequestMapping maps all URLs starting with "/students" to this controller
// Connected to: StudentService.java (Service layer for business logic)
// Returns view names that map to HTML templates in resources/templates/
@Controller
@RequestMapping("/students")
public class StudentController {
	
	// Injecting StudentService.java to access business logic methods
	// Service layer acts as intermediary between Controller and Repository
	@Autowired
	private StudentService studentService;
	
	// READ operation - Display list of students with pagination, search, and filters
	// URL: GET /students
	// Calls: StudentService.java methods (getAllStudents, searchStudentsByName, filterStudents)
	// Returns: student-list.html view
	@GetMapping
	public String listStudents(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "") String search,
			@RequestParam(defaultValue = "") String filterStandard,
			@RequestParam(defaultValue = "") String filterCity,
			Model model) {
		
		// Create PageRequest object for pagination (5 records per page)
		PageRequest pageRequest = PageRequest.of(page, 5);
		Page<Student> students;
		
		// Search by name if search parameter is provided
		if (!search.isEmpty()) {
			students = studentService.searchStudentsByName(search, pageRequest);
		} 
		// Filter by standard/city if filter parameters are provided
		else if (!filterStandard.isEmpty() || !filterCity.isEmpty()) {
			students = studentService.filterStudents(filterStandard, filterCity, pageRequest);
		} 
		// Get all students if no search/filter applied
		else {
			students = studentService.getAllStudents(pageRequest);
		}
		
		// Add data to model for rendering in student-list.html
		model.addAttribute("students", students.getContent());
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", students.getTotalPages());
		model.addAttribute("search", search);
		model.addAttribute("filterStandard", filterStandard);
		model.addAttribute("filterCity", filterCity);
		model.addAttribute("totalStudents", studentService.getTotalStudents());
		return "student-list";
	}
	
	// READ operation - Display dashboard with statistics
	// URL: GET /students/dashboard
	// Calls: StudentService.java methods for statistics
	// Returns: dashboard.html view
	@GetMapping("/dashboard")
	public String dashboard(Model model) {
		// Fetch statistics from StudentService.java
		model.addAttribute("totalStudents", studentService.getAllStudents().size());
		model.addAttribute("totalStandards", studentService.countDistinctStandards());
		model.addAttribute("totalCities", studentService.countDistinctCities());
		model.addAttribute("standardStats", studentService.getStudentsByStandard());
		model.addAttribute("cityStats", studentService.getStudentsByCity());
		return "dashboard";
	}
	
	// CREATE operation - Show form to add new student
	// URL: GET /students/new
	// Returns: student-form.html view with empty Student object
	@GetMapping("/new")
	public String showAddForm(Model model) {
		// Create new empty Student object for form binding
		model.addAttribute("student", new Student());
		return "student-form";
	}
	
	// CREATE/UPDATE operation - Save student to database
	// URL: POST /students
	// Calls: StudentService.java saveStudent() method
	// Redirects to: /students (list page)
	@PostMapping
	public String saveStudent(Student student) {
		// Save student using StudentService.java (handles both create and update)
		studentService.saveStudent(student);
		return "redirect:/students";
	}
	
	// UPDATE operation - Show form to edit existing student
	// URL: GET /students/edit/{id}
	// Calls: StudentService.java getStudentById() method
	// Returns: student-form.html view with populated Student object
	@GetMapping("/edit/{id}")
	public String showEditForm(@PathVariable Long id, Model model) {
		// Fetch student by ID from StudentService.java
		Student student = studentService.getStudentById(id);
		model.addAttribute("student", student);
		return "student-form";
	}
	
	// DELETE operation - Delete student from database
	// URL: GET /students/delete/{id}
	// Calls: StudentService.java deleteStudent() method
	// Redirects to: /students (list page)
	@GetMapping("/delete/{id}")
	public String deleteStudent(@PathVariable Long id) {
		// Delete student using StudentService.java
		studentService.deleteStudent(id);
		return "redirect:/students";
	}
}
