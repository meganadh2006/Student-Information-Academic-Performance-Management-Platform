package com.northstar.attendance;

public class AttendanceNotFoundException extends RuntimeException {
  public AttendanceNotFoundException(Long attendanceId) { super("Attendance record not found: " + attendanceId); }
}
