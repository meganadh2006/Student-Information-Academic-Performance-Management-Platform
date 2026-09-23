package com.northstar.student;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class StudentControllerTest {

  @Mock
  private StudentRepository studentRepository;

  @Mock
  private RestTemplate restTemplate;

  @InjectMocks
  private StudentController studentController;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
  }

  @Test
  void testGetAllStudents() {
    Student s1 = new Student("Alice", "Class 10", "A");
    Student s2 = new Student("Bob", "Class 10", "B");
    when(studentRepository.findAll()).thenReturn(List.of(s1, s2));

    List<Student> result = studentController.all();
    assertEquals(2, result.size());
  }

  @Test
  void testGetStudentByIdFound() {
    Student s1 = new Student("Alice", "Class 10", "A");
    s1.setId(1L);
    when(studentRepository.findById(1L)).thenReturn(Optional.of(s1));

    Student result = studentController.get(1L);
    assertNotNull(result);
    assertEquals("Alice", result.getName());
  }

  @Test
  void testExistsEndpoint() {
    when(studentRepository.existsById(1L)).thenReturn(true);
    when(studentRepository.existsById(99L)).thenReturn(false);

    assertTrue(studentController.exists(1L));
    assertFalse(studentController.exists(99L));
  }

  @Test
  void testCreateStudent() {
    StudentController.StudentRequest request = new StudentController.StudentRequest("Charlie", "Class 9", "C");
    Student savedStudent = new Student("Charlie", "Class 9", "C");
    savedStudent.setId(3L);

    when(studentRepository.save(any(Student.class))).thenReturn(savedStudent);

    Student result = studentController.create(request);
    assertNotNull(result);
    assertEquals(3L, result.getStudentId());
    assertEquals("Charlie", result.getName());
  }

  @Test
  void testGetReport() {
    Student s1 = new Student("Alice", "Class 10", "A");
    s1.setId(1L);
    when(studentRepository.findById(1L)).thenReturn(Optional.of(s1));

    Map<String, Object> report = studentController.getReport(1L);
    assertNotNull(report);
    assertTrue(report.containsKey("student"));
    assertTrue(report.containsKey("attendance"));
    assertTrue(report.containsKey("results"));
    assertTrue(report.containsKey("summary"));
  }
}
