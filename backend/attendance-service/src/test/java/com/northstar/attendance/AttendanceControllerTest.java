package com.northstar.attendance;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AttendanceControllerTest {

  @Mock
  private AttendanceRepository attendanceRepository;

  @Mock
  private StudentClient studentClient;

  @InjectMocks
  private AttendanceController attendanceController;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
  }

  @Test
  void testCreateAttendanceValidStudent() {
    LocalDate today = LocalDate.now();
    AttendanceController.Request request = new AttendanceController.Request(1L, today, Attendance.Status.PRESENT);

    when(studentClient.exists(1L)).thenReturn(true);
    Attendance saved = new Attendance(1L, today, Attendance.Status.PRESENT);
    saved.setId(10L);
    when(attendanceRepository.save(any(Attendance.class))).thenReturn(saved);

    Attendance result = attendanceController.create(request);
    assertNotNull(result);
    assertEquals(10L, result.getId());
    assertEquals(Attendance.Status.PRESENT, result.getStatus());
  }

  @Test
  void testCreateAttendanceInvalidStudentThrowsException() {
    LocalDate today = LocalDate.now();
    AttendanceController.Request request = new AttendanceController.Request(999L, today, Attendance.Status.PRESENT);

    when(studentClient.exists(999L)).thenReturn(false);

    assertThrows(StudentNotFoundException.class, () -> attendanceController.create(request));
  }

  @Test
  void testGetAttendanceByStudent() {
    LocalDate today = LocalDate.now();
    Attendance a1 = new Attendance(1L, today, Attendance.Status.PRESENT);
    when(attendanceRepository.findByStudentId(1L)).thenReturn(List.of(a1));

    List<Attendance> results = attendanceController.byStudent(1L);
    assertEquals(1, results.size());
    assertEquals(1L, results.get(0).getStudentId());
  }
}
