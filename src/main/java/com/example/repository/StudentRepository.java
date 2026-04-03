package com.example.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.entity.Student;

// Repository Layer - Data Access Layer for Student entity
// @Repository annotation marks this as a Spring Data JPA repository
// Extends JpaRepository<Student, Long> which provides built-in CRUD methods:
// - save(), findAll(), findById(), deleteById(), count(), etc.
// Connected to: Student.java (Entity class)
// Used by: StudentService.java (Service layer)
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	
	// Custom JPQL query - Get all students sorted by standard (highest to lowest)
	// ORDER BY CAST(s.standard AS INTEGER) DESC - Converts standard to integer and sorts descending
	// Used by: StudentService.java getAllStudents() method
	// Returns paginated results sorted by standard in descending order
	@Query("SELECT s FROM Student s ORDER BY CAST(s.standard AS INTEGER) DESC")
	Page<Student> findAll(Pageable pageable);
	
	// Custom query method - Search students by name (case-insensitive, partial match)
	// Spring Data JPA automatically implements this method based on method name
	// Used by: StudentService.java searchStudentsByName() method
	// Returns paginated results
	Page<Student> findByStudentNameContainingIgnoreCase(String name, Pageable pageable);
	
	// Custom JPQL query - Filter students by standard and/or city with sorting
	// @Query annotation defines custom JPQL (Java Persistence Query Language)
	// @Param binds method parameters to query parameters
	// ORDER BY CAST(s.standard AS INTEGER) DESC - Sorts by standard highest to lowest
	// Used by: StudentService.java filterStudents() method
	// Supports dynamic filtering (empty string means no filter applied)
	@Query("SELECT s FROM Student s WHERE " +
	       "(:standard = '' OR s.standard = :standard) AND " +
	       "(:city = '' OR s.city = :city) " +
	       "ORDER BY CAST(s.standard AS INTEGER) DESC")
	Page<Student> findByFilters(@Param("standard") String standard, 
	                             @Param("city") String city, 
	                             Pageable pageable);
	
	// Aggregate query - Count unique standards in database
	// Used by: StudentService.java countDistinctStandards() method
	// Returns count for dashboard statistics
	@Query("SELECT COUNT(DISTINCT s.standard) FROM Student s")
	Long countDistinctStandards();
	
	// Aggregate query - Count unique cities in database
	// Used by: StudentService.java countDistinctCities() method
	// Returns count for dashboard statistics
	@Query("SELECT COUNT(DISTINCT s.city) FROM Student s")
	Long countDistinctCities();
	
	// Group by query - Get student count grouped by standard
	// Used by: StudentService.java getStudentsByStandard() method
	// Returns array of [standard, count] for dashboard charts
	@Query("SELECT s.standard as label, COUNT(s) as count FROM Student s GROUP BY s.standard")
	List<Object[]> getStudentsByStandard();
	
	// Group by query - Get student count grouped by city
	// Used by: StudentService.java getStudentsByCity() method
	// Returns array of [city, count] for dashboard charts
	@Query("SELECT s.city as label, COUNT(s) as count FROM Student s GROUP BY s.city")
	List<Object[]> getStudentsByCity();
}
