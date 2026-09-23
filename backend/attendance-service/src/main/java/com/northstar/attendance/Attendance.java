package com.northstar.attendance;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity @Table(name="attendance")
public class Attendance { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long attendanceId; @Column(nullable=false) private Long studentId; @Column(nullable=false) private LocalDate date; @Enumerated(EnumType.STRING) @Column(nullable=false) private Status status; public Attendance(){} public Attendance(Long studentId,LocalDate date,Status status){this.studentId=studentId;this.date=date;this.status=status;} public Long getAttendanceId(){return attendanceId;} public Long getId(){return attendanceId;} public void setAttendanceId(Long v){attendanceId=v;} public void setId(Long v){attendanceId=v;} public Long getStudentId(){return studentId;} public LocalDate getDate(){return date;} public Status getStatus(){return status;} public void setStudentId(Long v){studentId=v;} public void setDate(LocalDate v){date=v;} public void setStatus(Status v){status=v;} public enum Status{PRESENT,ABSENT} }
