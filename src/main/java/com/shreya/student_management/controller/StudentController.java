
package com.shreya.student_management.controller;

import com.shreya.student_management.dto.StudentRequestDTO;
import com.shreya.student_management.dto.StudentResponseDTO;
import com.shreya.student_management.service.StudentService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Create student
    @PostMapping
    public StudentResponseDTO createStudent(
            @Valid @RequestBody StudentRequestDTO studentRequestDTO) {

        return studentService.saveStudent(studentRequestDTO);
    }

    // Get all students
    @GetMapping
    public List<StudentResponseDTO> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get students with pagination
    @GetMapping("/paginated")
    public Page<StudentResponseDTO> getStudentsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return studentService.getStudentsWithPagination(page, size);
    }

    // Get students with sorting
    @GetMapping("/sorted")
    public List<StudentResponseDTO> getStudentsWithSorting(
            @RequestParam(defaultValue = "firstName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return studentService.getStudentsWithSorting(sortBy, direction);
    }

    // Get student by ID
    @GetMapping("/{id}")
    public StudentResponseDTO getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully!";
    }

    @PutMapping("/{id}")
    public StudentResponseDTO updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDTO studentRequestDTO) {

        return studentService.updateStudent(id, studentRequestDTO);
    }
}
