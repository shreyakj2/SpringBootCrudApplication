
package com.shreya.student_management.service;

import com.shreya.student_management.entity.Student;
import com.shreya.student_management.repository.StudentRepository;
import org.springframework.stereotype.Service;
import com.shreya.student_management.exception.StudentNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import com.shreya.student_management.dto.StudentRequestDTO;
import com.shreya.student_management.dto.StudentResponseDTO;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class StudentService {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;

    // Constructor injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Convert Request DTO to Student entity
    private Student convertToEntity(StudentRequestDTO dto) {

        Student student = new Student();

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());

        return student;
    }

    // Convert Student entity to Response DTO
    public StudentResponseDTO saveStudent(StudentRequestDTO dto) {

        logger.info("Creating a new student with email: {}", dto.getEmail());

        Student student = convertToEntity(dto);

        Student savedStudent = studentRepository.save(student);

        return convertToResponseDTO(savedStudent);
    }

    // Convert Student entity to Response DTO
    private StudentResponseDTO convertToResponseDTO(Student student) {

        return new StudentResponseDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail()
        );
    }

    // Get all students using Response DTO
    public List<StudentResponseDTO> getAllStudents() {

        logger.info("Fetching all students");

        return studentRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    public Page<StudentResponseDTO> getStudentsWithPagination(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return studentRepository.findAll(pageable)
                .map(this::convertToResponseDTO);
    }

    // Get students with sorting using Response DTO
    public List<StudentResponseDTO> getStudentsWithSorting(String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return studentRepository.findAll(sort)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Get student by ID using Response DTO
    public StudentResponseDTO getStudentById(Long id) {

        logger.info("Fetching student with ID: {}", id);

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with ID: " + id
                        )
                );

        return convertToResponseDTO(student);
    }

    // Delete student
    public void deleteStudent(Long id) {

        logger.info("Deleting student with ID: {}", id);

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with ID: " + id
                        )
                );

        studentRepository.delete(student);
    }

    // Update student using DTO
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO dto) {

        logger.info("Updating student with ID: {}", id);

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with ID: " + id
                        )
                );

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());

        Student updatedStudent = studentRepository.save(student);

        return convertToResponseDTO(updatedStudent);
    }
}
