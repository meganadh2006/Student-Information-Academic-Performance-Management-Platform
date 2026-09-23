CREATE DATABASE IF NOT EXISTS student_edu_db;
USE student_edu_db;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT NOT NULL AUTO_INCREMENT,
  username VARCHAR(255) NOT NULL,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(20) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_users_username (username),
  CONSTRAINT chk_users_role CHECK (role IN ('ADMIN', 'FACULTY', 'TEACHER'))
);

CREATE TABLE IF NOT EXISTS students (
  student_id BIGINT NOT NULL AUTO_INCREMENT,
  name VARCHAR(255) NOT NULL,
  class_name VARCHAR(255) NOT NULL,
  section VARCHAR(255) NOT NULL,
  PRIMARY KEY (student_id)
);

CREATE TABLE IF NOT EXISTS attendance (
  attendance_id BIGINT NOT NULL AUTO_INCREMENT,
  student_id BIGINT NOT NULL,
  date DATE NOT NULL,
  status VARCHAR(20) NOT NULL,
  PRIMARY KEY (attendance_id),
  CONSTRAINT chk_attendance_status CHECK (status IN ('PRESENT', 'ABSENT'))
);

CREATE TABLE IF NOT EXISTS results (
  result_id BIGINT NOT NULL AUTO_INCREMENT,
  student_id BIGINT NOT NULL,
  subject VARCHAR(255) NOT NULL,
  marks INT NOT NULL,
  PRIMARY KEY (result_id)
);

SHOW TABLES;
