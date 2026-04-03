================================================================================
                    STUDENT MANAGEMENT SYSTEM - README
================================================================================

PROJECT OVERVIEW:
-----------------
A CRUD-based web application built with Spring Boot to manage student records.
The application follows a layered architecture pattern and provides a web 
interface for creating, reading, updating, and deleting student information.

TECH STACK:
-----------
- Spring Boot 3.1.5
- Spring MVC (Web Layer)
- Spring Data JPA (Data Access Layer)
- MySQL 8 (Database)
- Thymeleaf (Template Engine)
- Maven (Build Tool)
- Java 17

DATABASE:
---------
Database Name: studentms
Table Name: STUDENT_MANAGEMENT_SYSTEM
Columns:
  - student_id (Primary Key, Auto-increment)
  - admission_id (VARCHAR) - Unique admission number
  - student_name (VARCHAR)
  - standard (VARCHAR)
  - city (VARCHAR)

LAYERED ARCHITECTURE:
---------------------
The application follows a 4-layer architecture:

1. PRESENTATION LAYER (View)
   - Location: src/main/resources/templates/
   - Files: dashboard.html, student-list.html, student-form.html
   - Purpose: User interface rendered using Thymeleaf

2. CONTROLLER LAYER
   - Location: src/main/java/com/example/controller/
   - File: StudentController.java
   - Purpose: Handles HTTP requests/responses, maps URLs to methods
   - Connects to: StudentService.java

3. SERVICE LAYER
   - Location: src/main/java/com/example/service/
   - File: StudentService.java
   - Purpose: Contains business logic, acts as intermediary
   - Connects to: StudentRepository.java

4. REPOSITORY LAYER (Data Access)
   - Location: src/main/java/com/example/repository/
   - File: StudentRepository.java
   - Purpose: Database operations using JPA
   - Connects to: Student.java (Entity)

5. ENTITY LAYER (Model)
   - Location: src/main/java/com/example/entity/
   - File: Student.java
   - Purpose: Represents database table structure

================================================================================
                        NEW FEATURES (UPDATED)
================================================================================

1. ADMISSION ID COLUMN:
   - Added new "admissionId" field to Student entity
   - Displayed in student list and form
   - Unique identifier for each student's admission

2. DYNAMIC SERIAL NUMBER (S.No):
   - Automatically generated based on pagination and row position
   - Formula: (currentPage * 5) + rowNumber
   - Auto-arranges when records are deleted
   - Starts from 1, 2, 3, 4, 5... on each page
   - Example: Page 1 shows 1-5, Page 2 shows 6-10, etc.
   - When a record is deleted, S.No automatically recalculates

3. AUTO-SORTED STANDARD COLUMN (HIGHEST TO LOWEST):
   - Students are automatically sorted by standard in descending order
   - Highest standard (e.g., 10th) appears first
   - Lowest standard (e.g., 1st) appears last
   - Sorting applied to:
     * getAllStudents() - Main student list
     * filterStudents() - When filtering by standard/city
   - Sorting uses: ORDER BY CAST(s.standard AS INTEGER) DESC
   - Converts standard to integer for proper numeric sorting

HOW STANDARD SORTING WORKS:
---------------------------
Example with mixed standards:
  Before Sorting:
    S.No | Admission ID | Name    | Standard
    1    | ADM001       | John    | 8
    2    | ADM002       | Jane    | 10
    3    | ADM003       | Bob     | 9
    4    | ADM004       | Alice   | 10
    5    | ADM005       | Charlie | 7

  After Sorting (Highest to Lowest):
    S.No | Admission ID | Name    | Standard
    1    | ADM002       | Jane    | 10
    2    | ADM004       | Alice   | 10
    3    | ADM003       | Bob     | 9
    4    | ADM001       | John    | 8
    5    | ADM005       | Charlie | 7

HOW S.No AUTO-ARRANGES:
-----------------------
The S.No is calculated dynamically in the Thymeleaf template:
- Formula: currentPage * 5 + loop.count
- This ensures sequential numbering across all pages
- When records are deleted, the database query returns fresh results
- S.No recalculates automatically based on new result set

================================================================================
                        APPLICATION FLOW (START TO END)
================================================================================

STARTUP FLOW:
-------------
1. StudentMSApplication.java (Main Class)
   └─> Spring Boot initializes and scans com.example package
       └─> Loads application.properties configuration
           └─> Connects to MySQL database (localhost:3306/studentms)
               └─> Creates/Updates STUDENT_MANAGEMENT_SYSTEM table
                   └─> Initializes Spring Beans:
                       - StudentController.java
                       - StudentService.java
                       - StudentRepository.java
                   └─> Application starts on port 8080

CRUD OPERATIONS FLOW:
---------------------

1. CREATE (Add New Student):
   ┌─────────────────────────────────────────────────────────────────┐
   │ User clicks "Add Student" button                                │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ Browser: GET /students/new                                      │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentController.showAddForm()                                 │
   │ - Creates empty Student object                                  │
   │ - Returns student-form.html view                                │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ User fills form (Admission ID, Name, Standard, City)            │
   │ and clicks "Save"                                               │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ Browser: POST /students (with form data)                        │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentController.saveStudent(student)                          │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentService.saveStudent(student)                             │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentRepository.save(student)                                 │
   │ - JPA inserts record into MySQL database                        │
   │ - Includes: admissionId, studentName, standard, city            │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ Redirect to: /students (Student List Page)                      │
   │ - Students sorted by standard (highest to lowest)               │
   │ - S.No auto-calculates for all records                          │
   └─────────────────────────────────────────────────────────────────┘

2. READ (View All Students with S.No and Sorted Standard):
   ┌─────────────────────────────────────────────────────────────────┐
   │ Browser: GET /students                                          │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentController.listStudents()                                │
   │ - Receives pagination, search, filter parameters                │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentService.getAllStudents(pageable)                         │
   │ OR StudentService.searchStudentsByName()                        │
   │ OR StudentService.filterStudents()                              │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentRepository.findAll(pageable)                             │
   │ - Sorted by: ORDER BY CAST(s.standard AS INTEGER) DESC          │
   │ OR StudentRepository.findByStudentNameContainingIgnoreCase()    │
   │ OR StudentRepository.findByFilters()                            │
   │ - JPA queries MySQL database with sorting                       │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ Returns: student-list.html with:                                │
   │ - S.No (dynamically calculated)                                 │
   │ - Admission ID                                                  │
   │ - Student Name                                                  │
   │ - Standard (sorted highest to lowest)                           │
   │ - City                                                          │
   └─────────────────────────────────────────────────────────────────┘

3. UPDATE (Edit Student):
   ┌─────────────────────────────────────────────────────────────────┐
   │ User clicks "Edit" button for a student                         │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ Browser: GET /students/edit/{id}                                │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentController.showEditForm(id)                              │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentService.getStudentById(id)                               │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentRepository.findById(id)                                  │
   │ - JPA fetches record from MySQL database                        │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ Returns: student-form.html with populated student data          │
   │ (including admissionId)                                         │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ User modifies form and clicks "Save"                            │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ Browser: POST /students (with updated data)                     │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentController.saveStudent(student)                          │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentService.updateStudent(student)                           │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentRepository.save(student)                                 │
   │ - JPA updates existing record in MySQL database                 │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ Redirect to: /students (Student List Page)                      │
   │ - Students re-sorted by standard (highest to lowest)            │
   │ - S.No auto-recalculates for all records                        │
   └─────────────────────────────────────────────────────────────────┘

4. DELETE (Remove Student - S.No Auto-Arranges):
   ┌─────────────────────────────────────────────────────────────────┐
   │ User clicks "Delete" button for a student                       │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ Browser: GET /students/delete/{id}                              │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentController.deleteStudent(id)                             │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentService.deleteStudent(id)                                │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentRepository.deleteById(id)                                │
   │ - JPA deletes record from MySQL database                        │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ Redirect to: /students (Student List Page)                      │
   │ - Students re-sorted by standard (highest to lowest)            │
   │ - S.No AUTOMATICALLY RE-ARRANGES (1, 2, 3, 4, 5...)            │
   │ - Remaining records get new sequential S.No values              │
   └─────────────────────────────────────────────────────────────────┘

5. DASHBOARD (View Statistics):
   ┌─────────────────────────────────────────────────────────────────┐
   │ Browser: GET /students/dashboard                                │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentController.dashboard()                                   │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentService calls multiple methods:                          │
   │ - getAllStudents()                                              │
   │ - countDistinctStandards()                                      │
   │ - countDistinctCities()                                         │
   │ - getStudentsByStandard()                                       │
   │ - getStudentsByCity()                                           │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ StudentRepository executes aggregate queries                    │
   │ - JPA runs COUNT, GROUP BY queries on MySQL                     │
   └─────────────────────────────────────────────────────────────────┘
                              ↓
   ┌─────────────────────────────────────────────────────────────────┐
   │ Returns: dashboard.html with statistics                         │
   └─────────────────────────────────────────────────────────────────┘

================================================================================
                        CLASS/INTERFACE CONNECTIONS
================================================================================

StudentMSApplication.java (Main Entry Point)
    │
    └─> Initializes Spring Boot Application
        │
        ├─> StudentController.java (Controller Layer)
        │       │
        │       └─> Uses StudentService.java (Service Layer)
        │               │
        │               └─> Uses StudentRepository.java (Repository Layer)
        │                       │
        │                       └─> Operates on Student.java (Entity)
        │                               │
        │                               └─> Maps to MySQL Table
        │
        └─> application.properties (Configuration)
                └─> Database connection settings

DEPENDENCY INJECTION FLOW:
--------------------------
1. Spring creates StudentRepository bean (JPA implementation)
2. Spring injects StudentRepository into StudentService
3. Spring injects StudentService into StudentController
4. Controller handles HTTP requests and delegates to Service
5. Service contains business logic and delegates to Repository
6. Repository performs database operations on Student entity

================================================================================
                        REST ENDPOINTS (URL MAPPINGS)
================================================================================

Base URL: http://localhost:8080

1. GET  /students                    - List all students (sorted by standard, with S.No)
2. GET  /students/dashboard          - View dashboard with statistics
3. GET  /students/new                - Show form to add new student
4. POST /students                    - Save student (create or update)
5. GET  /students/edit/{id}          - Show form to edit student
6. GET  /students/delete/{id}        - Delete student by ID (S.No auto-arranges)

Query Parameters:
- page: Page number for pagination (default: 0)
- search: Search students by name
- filterStandard: Filter by standard/grade
- filterCity: Filter by city

================================================================================
                        HOW TO RUN THE APPLICATION
================================================================================

PREREQUISITES:
--------------
1. Java 17 or higher installed
2. MySQL 8 installed and running
3. Maven installed
4. MySQL credentials configured in application.properties

STEPS:
------
1. Start MySQL server
2. Update database credentials in application.properties if needed
3. Open terminal in project root directory
4. Run: mvn clean install
5. Run: mvn spring-boot:run
6. Open browser and navigate to: http://localhost:8080/students

DATABASE SETUP:
---------------
The application automatically creates the database and table on startup
(spring.jpa.hibernate.ddl-auto=create-drop)

Note: Change ddl-auto to "update" for production to preserve data

================================================================================
                        PROJECT STRUCTURE SUMMARY
================================================================================

StudentMS/
├── src/main/java/com/example/
│   ├── StudentMSApplication.java      (Main Entry Point)
│   ├── controller/
│   │   └── StudentController.java     (Handles HTTP Requests)
│   ├── service/
│   │   └── StudentService.java        (Business Logic Layer)
│   ├── repository/
│   │   └── StudentRepository.java     (Data Access Layer with Sorting)
│   └── entity/
│       └── Student.java               (Database Entity)
├── src/main/resources/
│   ├── application.properties         (Configuration)
│   └── templates/
│       ├── dashboard.html             (Dashboard View)
│       ├── student-list.html          (List View with S.No)
│       └── student-form.html          (Form View with Admission ID)
└── pom.xml                            (Maven Dependencies)

================================================================================
                        KEY FEATURES
================================================================================

1. CRUD Operations (Create, Read, Update, Delete)
2. Pagination (5 records per page)
3. Search functionality (by student name)
4. Filter functionality (by standard and city)
5. Dashboard with statistics
6. Responsive web interface using Thymeleaf
7. Layered architecture for maintainability
8. JPA for database abstraction
9. RESTful URL design
10. Admission ID field for unique student identification
11. Dynamic Serial Number (S.No) that auto-arranges on deletion
12. Auto-calculating S.No based on pagination and row position
13. Auto-sorted Standard column (highest to lowest)
14. Numeric sorting for standard values

================================================================================
                        END OF README
================================================================================
