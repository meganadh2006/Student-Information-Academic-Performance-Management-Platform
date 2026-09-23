package com.northstar.attendance;

import java.time.LocalDate;
import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/attendance")
public class AttendanceController { private final AttendanceRepository repo; private final StudentClient students; public AttendanceController(AttendanceRepository repo,StudentClient students){this.repo=repo;this.students=students;}
 @GetMapping public List<Attendance> all(){return repo.findAll();} @GetMapping("/{id}") public Attendance get(@PathVariable Long id){return repo.findById(id).orElseThrow(() -> new AttendanceNotFoundException(id));} @GetMapping("/student/{studentId}") public List<Attendance> byStudent(@PathVariable Long studentId){return repo.findByStudentId(studentId);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Attendance create(@Valid @RequestBody Request r){if(!students.exists(r.studentId())) throw new StudentNotFoundException(r.studentId());return repo.save(new Attendance(r.studentId(),r.date(),r.status()));}
 @PutMapping("/{id}") public Attendance update(@PathVariable Long id,@Valid @RequestBody Request r){Attendance a=get(id);a.setStudentId(r.studentId());a.setDate(r.date());a.setStatus(r.status());return repo.save(a);} @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){get(id);repo.deleteById(id);} public record Request(@NotNull Long studentId,@NotNull LocalDate date,@NotNull Attendance.Status status){}
}
