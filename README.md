Student Management System
A Spring Boot application for managing student and course records, backed by a MySQL database and secured with Spring Security.

Acknowledgement:
I would like to express my sincere gratitude to Prof. Sagar Bansal for his invaluable guidance, constant support, and encouragement
throughout the development of this project, the Student Management System.His clear explanations, patience in resolving my doubts, and 
constructive feedback helped me understand the concepts of Java, Spring Boot, and database integration. His valuable suggestions at every stage
motivated me to improve my work and complete this project successfully.
Thank you, Sir, for your time, mentorship, and inspiration.

Features
Student and course management using JPA entities
MySQL persistence through Spring Data JPA (JpaRepository)
Basic authentication with Spring Security
Centralized error handling with a global exception handler
Automatic schema creation and update via Hibernate


PROJECT STURCUTURE

student-management
├── src
│   ├── main
│   │   ├── java/com/example/ucs067/student_management
│   │   │   ├── config          # Security configuration (SecurityConfig)
│   │   │   ├── controller      # REST controllers (HelloController)
│   │   │   ├── exception       # Global exception handling
│   │   │   ├── repository      # Spring Data JPA repositories (StudentRepository)
│   │   │   ├── Course.java     # Course entity
│   │   │   ├── Student.java    # Student entity
│   │   │   └── StudentManagementApplication.java
│   │   └── resources
│   │       └── application.properties
│   └── test
├── pom.xml
└── mvnw / mvnw.cmd

Future Improvements:
Add full CRUD endpoints for students and courses
Add input validation
Add unit and integration tests
Add a frontend or API documentation (Swagger / OpenAPI)
