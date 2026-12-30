# Student Management System

A RESTful Student Management Application built using Java, Spring Boot, Spring Data JPA, Hibernate, and MySQL.

This application allows users to perform CRUD (Create, Read, Update, Delete) operations on student records through REST APIs.

## Technologies Used

- Java 25
- Spring Boot 4.2.1
- Spring Data JPA
- Hibernate
- MySQL 8.4
- Maven
- JUnit 5
- Mockito
- MockMvc
- Jakarta Bean Validation
- REST APIs
- Postman
- Git and GitHub

## Features

- Create a new student record.
- Retrieve all student records.
- Retrieve a student record by ID.
- Update existing student information.
- Delete a student record.
- Store student information in a MySQL database.
- Perform database operations using Spring Data JPA.
- Expose RESTful APIs using Spring Boot.
- Validate student input using Jakarta Bean Validation.
- Validate required fields and email format.
- Handle exceptions globally using `@RestControllerAdvice`.
- Return structured error responses for validation failures and students not found.
- Write unit tests using JUnit 5 and Mockito.
- Test REST controllers using Spring Boot Test and MockMvc.

## Project Structure

```text
student-management/
│
├── src/main/java/com/shreya/student_management/
│   ├── controller/
│   │   └── StudentController.java
│   ├── entity/
│   │   └── Student.java
│   ├── repository/
│   │   └── StudentRepository.java
│   ├── service/
│   │   └── StudentService.java
│   ├── exception/
│   │   ├── ApiErrorResponse.java
│   │   ├── GlobalExceptionHandler.java
│   │   ├── StudentNotFoundException.java
│   │   └── ValidationErrorResponse.java
│   └── StudentManagementApplication.java
│
├── src/main/resources/
│   ├── application-example.properties
│   └── application.properties (local configuration)
│
├── src/test/java/com/shreya/student_management/
│   ├── controller/
│   │   └── StudentControllerTest.java
│   └── service/
│       └── StudentServiceTest.java
│
├── screenshots/
├── pom.xml
├── README.md
└── LICENSE
```

### Package Responsibilities

- **controller:** Handles incoming REST API requests.
- **service:** Contains business logic.
- **repository:** Communicates with the database.
- **entity:** Represents the Student database table.
- **exception:** Handles application exceptions and creates structured error responses.
- **test:** Contains service-layer unit tests and controller-layer tests.

## REST API Endpoints

Base URL: `http://localhost:8080/api/students`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Create a new student |
| GET | `/api/students` | Retrieve all students |
| GET | `/api/students/{id}` | Retrieve a student by ID |
| PUT | `/api/students/{id}` | Update student details |
| DELETE | `/api/students/{id}` | Delete a student |

## Sample API Request

### Create Student

**Endpoint:** `POST /api/students`

**Request Body:**

```json
{
  "firstName": "Shreya",
  "lastName": "Jaiwant",
  "email": "shreya@gmail.com"
}
```

**Sample Response:**

```json
{
  "id": 1,
  "firstName": "Shreya",
  "lastName": "Jaiwant",
  "email": "shreya@gmail.com"
}
```

## Input Validation

The application uses Jakarta Bean Validation annotations to validate student information.

- `@NotBlank`: Ensures first name, last name, and email are not empty.
- `@Email`: Validates the email address format.
- `@Valid`: Triggers validation in the controller before processing requests.

Invalid requests return HTTP `400 Bad Request` with structured validation error messages.

## Exception Handling

Global exception handling is implemented using `@RestControllerAdvice`.

The application handles:

- `StudentNotFoundException`: Returns HTTP `404 Not Found` when a student does not exist.
- `MethodArgumentNotValidException`: Returns HTTP `400 Bad Request` when input validation fails.

Error responses contain meaningful messages and appropriate HTTP status codes.

## Unit and Controller Testing

The application includes automated tests using JUnit 5, Mockito, and MockMvc.

### Service Layer Testing

`StudentServiceTest.java`

Tests business logic independently by mocking the repository using Mockito.

Test scenarios include:

- Retrieve all students.
- Retrieve a student by ID.
- Handle student not found.
- Create a student.
- Update a student.
- Delete a student.
- Handle empty student lists.
- Handle missing students during update and delete.

### Controller Layer Testing

`StudentControllerTest.java`

Uses `@WebMvcTest` and MockMvc to test REST API endpoints without starting a real server.

Test scenarios include:

- GET all students.
- GET student by ID.
- POST create student.
- PUT update student.
- DELETE student.
- Reject invalid email addresses.
- Reject missing first names.
- Reject missing last names.
- Reject missing email addresses.

### Run Tests

Execute all automated tests using Maven:

```bash
./mvnw test
```

**Latest test execution results:**

| Result | Count |
|---|---:|
| Tests run | 19 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

**Build Status: SUCCESS**

## How to Run the Project

### Prerequisites

Make sure you have installed:

- Java 25
- Maven
- MySQL 8.4
- IntelliJ IDEA or another Java IDE

### Steps

1. Clone the repository:

```bash
git clone https://github.com/shreyakj2/SpringBootCrudApplication.git
```

2. Navigate to the project folder:

```bash
cd SpringBootCrudApplication
```

3. Create a MySQL database:

```sql
CREATE DATABASE student_crud_db;
```

4. Configure your database credentials in `src/main/resources/application.properties`.

   You can use `application-example.properties` as a template. Replace the placeholder username and password with your own MySQL credentials.

5. Run the application:

```bash
./mvnw spring-boot:run
```

6. The application will start at:

`http://localhost:8080`

## API Testing

All REST API endpoints were tested using Postman.

The following operations were verified:

- POST: Successfully created student records.
- GET: Successfully retrieved all student records.
- GET by ID: Successfully retrieved individual student records.
- PUT: Successfully updated student information.
- DELETE: Successfully deleted student records.
- Validation: Invalid student input was rejected.
- Exception handling: Missing student records returned HTTP 404.

## Screenshots

### Create Student – POST API

![Create Student API](screenshots/postman-create-student.png)

### Get All Students – GET API

![Get All Students API](screenshots/postman-get-all-students.png)

### Update Student – PUT API

![Update Student API](screenshots/postman-update-student.png)

### Delete Student – DELETE API

![Delete Student API](screenshots/postman-delete-student.png)

### Validation Error – 400 Bad Request

This screenshot demonstrates email validation using an invalid email address.

![Validation Error](screenshots/postman-validation-error.png)

## Author

Shreya Jaiwant

GitHub: [shreyakj2](https://github.com/shreyakj2)