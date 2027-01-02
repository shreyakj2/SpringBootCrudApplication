
package com.shreya.student_management.controller;

import com.shreya.student_management.dto.StudentRequestDTO;
import com.shreya.student_management.dto.StudentResponseDTO;
import com.shreya.student_management.service.StudentService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

import com.shreya.student_management.auth.JwtAuthenticationFilter;

@WebMvcTest(StudentController.class)
@AutoConfigureMockMvc(addFilters = false)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Test
    void testGetAllStudents() throws Exception {

        StudentResponseDTO student = new StudentResponseDTO(
                1L, "John", "Smith", "john@gmail.com"
        );

        when(studentService.getAllStudents())
                .thenReturn(java.util.List.of(student));

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].firstName").value("John"))
                .andExpect(jsonPath("$[0].lastName").value("Smith"))
                .andExpect(jsonPath("$[0].email").value("john@gmail.com"));
    }

    @Test
    void testGetStudentById() throws Exception {

        StudentResponseDTO student = new StudentResponseDTO(
                1L, "John", "Smith", "john@gmail.com"
        );

        when(studentService.getStudentById(1L))
                .thenReturn(student);

        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Smith"))
                .andExpect(jsonPath("$.email").value("john@gmail.com"));
    }

    @Test
    void testCreateStudent() throws Exception {

        StudentResponseDTO student = new StudentResponseDTO(
                1L, "Shreya", "Jaiwant", "shreya@gmail.com"
        );

        when(studentService.saveStudent(any(StudentRequestDTO.class)))
                .thenReturn(student);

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

        StudentResponseDTO student = new StudentResponseDTO(
                1L, "Shreya Updated", "Jaiwant",
                "shreya.updated@gmail.com"
        );

        when(studentService.updateStudent(
                eq(1L),
                any(StudentRequestDTO.class)
        )).thenReturn(student);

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

        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Student deleted successfully!"));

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