package com.northstar.attendance;

public class StudentNotFoundException extends RuntimeException {
  public StudentNotFoundException(Long studentId) { super("Student not found: " + studentId); }
}
