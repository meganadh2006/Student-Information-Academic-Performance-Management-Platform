package com.northstar.student;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity 
@Table(name="students")
public class Student {
  @Id 
  @GeneratedValue(strategy=GenerationType.IDENTITY) 
  @Column(name="student_id") 
  private Long studentId;

  @Column(nullable=false) 
  private String name;

  @Column(name="class_name", nullable=false) 
  private String className;

  @Column(nullable=false) 
  private String section;

  @Column(name="date_of_birth")
  private String dateOfBirth;

  @Column(name="gender")
  private String gender;

  @Column(name="email")
  private String email;

  @Column(name="phone")
  private String phone;

  @Column(name="address")
  private String address;

  @Column(name="academic_year")
  private String academicYear;

  public Student() {}

  public Student(String name, String className, String section) {
    this.name = name;
    this.className = className;
    this.section = section;
  }

  public Student(String name, String className, String section, String dateOfBirth, String gender, String email, String phone, String address, String academicYear) {
    this.name = name;
    this.className = className;
    this.section = section;
    this.dateOfBirth = dateOfBirth;
    this.gender = gender;
    this.email = email;
    this.phone = phone;
    this.address = address;
    this.academicYear = academicYear;
  }

  public Long getStudentId() { return studentId; }
  public void setId(Long id) { this.studentId = id; }
  public String getName() { return name; }
  
  @JsonProperty("class")
  public String getClassName() { return className; }
  
  public String getSection() { return section; }

  public String getDateOfBirth() { 
    return dateOfBirth != null && !dateOfBirth.isBlank() ? dateOfBirth : "2008-05-15"; 
  }

  public String getGender() { 
    return gender != null && !gender.isBlank() ? gender : "Male"; 
  }

  public String getEmail() { 
    if (email != null && !email.isBlank()) return email;
    String cleanName = name != null ? name.toLowerCase().replaceAll("[^a-z0-9]", "") : "student";
    return cleanName + "@edupulse.edu"; 
  }

  public String getPhone() { 
    return phone != null && !phone.isBlank() ? phone : "+1 (555) 019-2831"; 
  }

  public String getAddress() { 
    return address != null && !address.isBlank() ? address : "100 Academy Campus Dr, EduPulse City"; 
  }

  public String getAcademicYear() { 
    return academicYear != null && !academicYear.isBlank() ? academicYear : "2025-2026"; 
  }

  public void setName(String value) { name = value; }
  public void setClassName(String value) { className = value; }
  public void setSection(String value) { section = value; }
  public void setDateOfBirth(String value) { dateOfBirth = value; }
  public void setGender(String value) { gender = value; }
  public void setEmail(String value) { email = value; }
  public void setPhone(String value) { phone = value; }
  public void setAddress(String value) { address = value; }
  public void setAcademicYear(String value) { academicYear = value; }
}
