
package com.shreya.student_management.service;

import com.shreya.student_management.dto.StudentRequestDTO;
import com.shreya.student_management.dto.StudentResponseDTO;
import com.shreya.student_management.entity.Student;
import com.shreya.student_management.exception.StudentNotFoundException;
import com.shreya.student_management.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void testGetAllStudents() {

        Student student = new Student();
        student.setFirstName("John");
        student.setLastName("Smith");
        student.setEmail("john@gmail.com");

        when(studentRepository.findAll())
                .thenReturn(List.of(student));

        List<StudentResponseDTO> result = studentService.getAllStudents();

        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getFirstName());
    }

    @Test
    void testGetStudentById() {

        Student student = new Student();
        student.setFirstName("John");
        student.setLastName("Smith");
        student.setEmail("john@gmail.com");

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        StudentResponseDTO result = studentService.getStudentById(1L);

        assertEquals("John", result.getFirstName());
        assertEquals("Smith", result.getLastName());
    }

    @Test
    void testGetStudentByIdNotFound() {

        when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.getStudentById(999L)
        );
    }

    @Test
    void testCreateStudent() {

        StudentRequestDTO request = new StudentRequestDTO();
        request.setFirstName("Shreya");
        request.setLastName("Jaiwant");
        request.setEmail("shreya@gmail.com");

        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> {
                    Student saved = invocation.getArgument(0);
                    saved.setId(1L);
                    return saved;
                });

        StudentResponseDTO result = studentService.saveStudent(request);

        assertEquals("Shreya", result.getFirstName());
        assertEquals("Jaiwant", result.getLastName());
        assertEquals("shreya@gmail.com", result.getEmail());

        verify(studentRepository).save(any(Student.class));
    }

    @Test
    void testUpdateStudent() {

        Student existingStudent = new Student();
        existingStudent.setFirstName("John");
        existingStudent.setLastName("Smith");
        existingStudent.setEmail("john@gmail.com");

        StudentRequestDTO request = new StudentRequestDTO();
        request.setFirstName("John Updated");
        request.setLastName("Smith");
        request.setEmail("john.updated@gmail.com");

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(existingStudent));

        when(studentRepository.save(existingStudent))
                .thenReturn(existingStudent);

        StudentResponseDTO result = studentService.updateStudent(1L, request);

        assertEquals("John Updated", result.getFirstName());
        assertEquals("john.updated@gmail.com", result.getEmail());

        verify(studentRepository).save(existingStudent);
    }

    @Test
    void testDeleteStudent() {

        Student student = new Student();
        student.setFirstName("John");
        student.setLastName("Smith");
        student.setEmail("john@gmail.com");

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        studentService.deleteStudent(1L);

        verify(studentRepository).delete(student);
    }

    @Test
    void testDeleteStudentNotFound() {

        when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.deleteStudent(999L)
        );
    }

    @Test
    void testUpdateStudentNotFound() {

        StudentRequestDTO request = new StudentRequestDTO();
        request.setFirstName("John");
        request.setLastName("Smith");
        request.setEmail("john@gmail.com");

        when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.updateStudent(999L, request)
        );
    }

    @Test
    void testGetAllStudentsWhenEmpty() {

        when(studentRepository.findAll())
                .thenReturn(new ArrayList<>());

        List<StudentResponseDTO> result = studentService.getAllStudents();

        assertTrue(result.isEmpty());
        verify(studentRepository).findAll();
    }
}