package com.shreya.student_management.service;

import com.shreya.student_management.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.shreya.student_management.entity.Student;
import org.mockito.Mockito;
import org.junit.jupiter.api.Assertions;
import java.util.Optional;
import com.shreya.student_management.exception.StudentNotFoundException;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void testGetAllStudents() {

        // Arrange
        List<Student> students = new ArrayList<>();

        Student student = new Student();
        student.setFirstName("John");
        student.setLastName("Smith");
        student.setEmail("john@gmail.com");

        students.add(student);

        Mockito.when(studentRepository.findAll())
                .thenReturn(students);

        // Act
        List<Student> result = studentService.getAllStudents();

        // Assert
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("John", result.get(0).getFirstName());
    }
    @Test
    void testGetStudentById() {

        // Arrange
        Student student = new Student();
        student.setFirstName("John");
        student.setLastName("Smith");
        student.setEmail("john@gmail.com");

        Mockito.when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        // Act
        Student result = studentService.getStudentById(1L);

        // Assert
        Assertions.assertEquals("John", result.getFirstName());
        Assertions.assertEquals("Smith", result.getLastName());
    }
    @Test
    void testGetStudentByIdNotFound() {

        // Arrange
        Mockito.when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        // Act and Assert
        Assertions.assertThrows(
                StudentNotFoundException.class,
                () -> studentService.getStudentById(999L)
        );
    }
    @Test
    void testCreateStudent() {

        // Arrange
        Student student = new Student();
        student.setFirstName("Shreya");
        student.setLastName("Jaiwant");
        student.setEmail("shreya@gmail.com");

        Mockito.when(studentRepository.save(student))
                .thenReturn(student);

        // Act
        Student result = studentService.saveStudent(student);

        // Assert
        Assertions.assertEquals("Shreya", result.getFirstName());
        Assertions.assertEquals("Jaiwant", result.getLastName());

        Mockito.verify(studentRepository).save(student);
    }
    @Test
    void testUpdateStudent() {

        // Arrange
        Student existingStudent = new Student();
        existingStudent.setFirstName("John");
        existingStudent.setLastName("Smith");
        existingStudent.setEmail("john@gmail.com");

        Student updatedStudent = new Student();
        updatedStudent.setFirstName("John Updated");
        updatedStudent.setLastName("Smith");
        updatedStudent.setEmail("john.updated@gmail.com");

        Mockito.when(studentRepository.findById(1L))
                .thenReturn(Optional.of(existingStudent));

        Mockito.when(studentRepository.save(existingStudent))
                .thenReturn(existingStudent);

        // Act
        Student result = studentService.updateStudent(1L, updatedStudent);

        // Assert
        Assertions.assertEquals("John Updated", result.getFirstName());
        Assertions.assertEquals("john.updated@gmail.com", result.getEmail());

        Mockito.verify(studentRepository).save(existingStudent);
    }
    @Test
    void testDeleteStudent() {

        // Arrange
        Student student = new Student();
        student.setFirstName("John");
        student.setLastName("Smith");
        student.setEmail("john@gmail.com");

        Mockito.when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        // Act
        studentService.deleteStudent(1L);

        // Assert
        Mockito.verify(studentRepository).delete(student);
    }
    @Test
    void testDeleteStudentNotFound() {

        // Arrange
        Mockito.when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        // Act and Assert
        Assertions.assertThrows(
                StudentNotFoundException.class,
                () -> studentService.deleteStudent(999L)
        );
    }
    @Test
    void testUpdateStudentNotFound() {

        // Arrange
        Student updatedStudent = new Student();

        Mockito.when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        // Act and Assert
        Assertions.assertThrows(
                StudentNotFoundException.class,
                () -> studentService.updateStudent(999L, updatedStudent)
        );
    }
    @Test
    void testGetAllStudentsWhenEmpty() {

        // Arrange
        Mockito.when(studentRepository.findAll())
                .thenReturn(new ArrayList<>());

        // Act
        List<Student> result = studentService.getAllStudents();

        // Assert
        Assertions.assertTrue(result.isEmpty());
        Mockito.verify(studentRepository).findAll();
    }
}