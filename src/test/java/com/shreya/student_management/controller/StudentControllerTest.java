package com.shreya.student_management.controller;

import com.shreya.student_management.service.StudentService;
import org.junit.jupiter.api.Test;
import com.shreya.student_management.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import com.shreya.student_management.controller.StudentController;
import java.util.ArrayList;
import java.util.List;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    @Test
    void testGetAllStudents() throws Exception {

        // Arrange
        List<Student> students = new ArrayList<>();

        Student student = new Student();
        student.setFirstName("John");
        student.setLastName("Smith");
        student.setEmail("john@gmail.com");

        students.add(student);

        when(studentService.getAllStudents())
                .thenReturn(students);

        // Act and Assert
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].firstName").value("John"))
                .andExpect(jsonPath("$[0].lastName").value("Smith"))
                .andExpect(jsonPath("$[0].email").value("john@gmail.com"));
    }
    @Test
    void testGetStudentById() throws Exception {

        // Arrange
        Student student = new Student();
        student.setFirstName("John");
        student.setLastName("Smith");
        student.setEmail("john@gmail.com");

        when(studentService.getStudentById(1L))
                .thenReturn(student);

        // Act and Assert
        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Smith"))
                .andExpect(jsonPath("$.email").value("john@gmail.com"));
    }
    @Test
    void testCreateStudent() throws Exception {

        // Arrange
        Student student = new Student();
        student.setFirstName("Shreya");
        student.setLastName("Jaiwant");
        student.setEmail("shreya@gmail.com");

        when(studentService.saveStudent(any(Student.class)))
                .thenReturn(student);

        // Act and Assert
        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "firstName": "Shreya",
                                "lastName": "Jaiwant",
                                "email": "shreya@gmail.com"
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Shreya"))
                .andExpect(jsonPath("$.lastName").value("Jaiwant"))
                .andExpect(jsonPath("$.email").value("shreya@gmail.com"));
    }
    @Test
    void testUpdateStudent() throws Exception {

        // Arrange
        Student student = new Student();
        student.setFirstName("Shreya Updated");
        student.setLastName("Jaiwant");
        student.setEmail("shreya.updated@gmail.com");

        when(studentService.updateStudent(
                org.mockito.ArgumentMatchers.eq(1L),
                any(Student.class)
        )).thenReturn(student);

        // Act and Assert
        mockMvc.perform(put("/api/students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "firstName": "Shreya Updated",
                                "lastName": "Jaiwant",
                                "email": "shreya.updated@gmail.com"
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Shreya Updated"))
                .andExpect(jsonPath("$.email").value("shreya.updated@gmail.com"));
    }
    @Test
    void testDeleteStudent() throws Exception {

        // Act and Assert
        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Student deleted successfully!"));

        // Verify
        verify(studentService).deleteStudent(1L);
    }
    @Test
    void testCreateStudentWithInvalidEmail() throws Exception {

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "firstName": "John",
                                "lastName": "Smith",
                                "email": "john123"
                            }
                            """))
                .andExpect(status().isBadRequest());
    }
    @Test
    void testCreateStudentWithMissingFirstName() throws Exception {

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "firstName": "",
                                "lastName": "Smith",
                                "email": "john@gmail.com"
                            }
                            """))
                .andExpect(status().isBadRequest());
    }
    @Test
    void testCreateStudentWithMissingLastName() throws Exception {

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "firstName": "John",
                                "lastName": "",
                                "email": "john@gmail.com"
                            }
                            """))
                .andExpect(status().isBadRequest());
    }
    @Test
    void testCreateStudentWithMissingEmail() throws Exception {

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "firstName": "John",
                                "lastName": "Smith",
                                "email": ""
                            }
                            """))
                .andExpect(status().isBadRequest());
    }
}