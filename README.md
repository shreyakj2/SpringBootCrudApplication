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
│   └── StudentManagementApplication.java
│
├── src/main/resources/
│   ├── application.properties
│   └── application-example.properties
│
├── src/test/
├── pom.xml
└── README.md
```

This explains the responsibility of each package:

- **controller:** Handles incoming REST API requests.
- **service:** Contains business logic.
- **repository:** Communicates with the database.
- **entity:** Represents the Student database table.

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

## Screenshots

### Create Student – POST API

![Create Student API](screenshots/postman-create-student.png)

### Get All Students – GET API

![Get All Students API](screenshots/postman-get-all-students.png)

### Update Student – PUT API

![Update Student API](screenshots/postman-update-student.png)

### Delete Student – DELETE API

![Delete Student API](screenshots/postman-delete-student.png)