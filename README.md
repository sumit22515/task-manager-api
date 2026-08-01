# Task Management REST API

## Overview
The Task Management REST API is a robust, secure, and scalable backend service engineered with Java 17 and Spring Boot 3. It provides comprehensive endpoints for user authentication, project creation, and task tracking. The architecture emphasizes stateless communication, strict relational database mapping, and standardized API responses.

## Technical Architecture
- **Framework:** Spring Boot 3.x (Spring Web, Spring Data JPA, Spring Security)
- **Language:** Java 17
- **Database:** MySQL 8.0
- **Authentication:** JSON Web Token (JWT) with BCrypt Password Hashing
- **Build Tool:** Maven
- **Documentation:** Swagger UI / OpenAPI 3.0

## Core Features and Implementation Details
- **Stateless Authentication:** Implemented Spring Security 6 with custom JWT filters. The application issues encrypted tokens upon successful authentication, ensuring stateless, session-free request authorization.
- **Relational Integrity:** Designed a normalized database schema in MySQL. Utilized Hibernate/JPA annotations (`@OneToMany`, `@ManyToOne`) to manage complex entity relationships and cascading operations between Users, Projects, and Tasks.
- **Data Validation and Exception Handling:** Integrated Spring Boot Validation to sanitize inputs and implemented a global `@ControllerAdvice` exception handler to ensure consistent, standard error responses across all API endpoints.

## Documentation
Comprehensive system documentation is available in the `/docs` directory:
- [API Endpoints Documentation](docs/API_DOCS.md)
- [Entity-Relationship (ER) Diagram](docs/ER_DIAGRAM.md)

## Local Environment Setup

### System Requirements
- Java Development Kit (JDK) 17 or higher
- MySQL Server (Port 3306)
- Apache Maven

### Installation and Execution
1. Clone the repository to your local machine:
   ```bash
   git clone https://github.com/Sumit22515/task-manager-api.git
   cd task-manager-api
   ```
2. Provision a local MySQL database named `task_manager_db`. Ensure your local MySQL credentials match the application configuration (default: root/root).
3. Compile and execute the application utilizing the Maven wrapper:
   ```bash
   ./mvnw.cmd spring-boot:run
   ```
4. The application will initialize the embedded Tomcat server on `http://localhost:8081`.

### API Testing via Swagger
Interactive API documentation and testing capabilities are automatically generated and exposed upon application startup at:
`http://localhost:8081/swagger-ui.html`
