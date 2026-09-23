package com.northstar.result;

import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController 
@RequestMapping("/api/results") 
public class ResultController { 
    private final ResultRepository repo; 
    private final StudentClient students; 

    public ResultController(ResultRepository repo, StudentClient students){
        this.repo = repo;
        this.students = students;
    } 

    @GetMapping 
    public List<Result> all(){ return repo.findAll(); } 

    @GetMapping("/{id}") 
    public Result get(@PathVariable Long id){ 
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Result not found")); 
    } 

    @GetMapping("/student/{studentId}") 
    public List<Result> byStudent(@PathVariable Long studentId){ 
        return repo.findByStudentId(studentId); 
    } 

    @GetMapping("/student/{studentId}/summary") 
    public List<Result> summary(@PathVariable Long studentId){ 
        return byStudent(studentId); 
    } 

    @PostMapping 
    @ResponseStatus(HttpStatus.CREATED) 
    public Result create(@Valid @RequestBody Request r){
        if(!students.exists(r.studentId())) throw new RuntimeException("Student not found");
        int sem = r.semester() != null ? r.semester() : 1;
        String st = r.status() != null ? r.status() : "REGISTERED";
        return repo.save(new Result(r.studentId(), sem, r.subject(), r.internalMarks(), r.externalMarks(), st));
    } 

    @PutMapping("/{id}") 
    public Result update(@PathVariable Long id, @Valid @RequestBody Request r){
        Result x = get(id);
        x.setStudentId(r.studentId());
        if (r.semester() != null) x.setSemester(r.semester());
        x.setSubject(r.subject());
        x.setMarksBreakdown(r.internalMarks(), r.externalMarks());
        if (r.status() != null) x.setStatus(r.status());
        return repo.save(x);
    } 

    @DeleteMapping("/{id}") 
    @ResponseStatus(HttpStatus.NO_CONTENT) 
    public void delete(@PathVariable Long id){
        get(id);
        repo.deleteById(id);
    } 

    public record Request(
        @NotNull Long studentId,
        Integer semester,
        @NotBlank String subject,
        @NotNull @Min(0) @Max(40) Integer internalMarks,
        @NotNull @Min(0) @Max(60) Integer externalMarks,
        String status
    ){} 
}
