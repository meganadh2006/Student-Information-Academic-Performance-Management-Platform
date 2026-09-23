package com.northstar.result;

import jakarta.persistence.*;

@Entity 
@Table(name="results")
public class Result { 
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY) 
    private Long resultId; 
    
    @Column(nullable=false) 
    private Long studentId; 

    @Column private Integer semester;
    
    @Column(nullable=false) 
    private String subject; 
    
    @Column(nullable=false) 
    private Integer marks; 
    
    @Column private Integer internalMarks; 
    @Column private Integer externalMarks; 
    @Column private String status; // REGISTERED or NOT_REGISTERED

    public Result(){} 

    public Result(Long studentId, String subject, Integer internalMarks, Integer externalMarks){
        this(studentId, 1, subject, internalMarks, externalMarks, "REGISTERED");
    } 

    public Result(Long studentId, Integer semester, String subject, Integer internalMarks, Integer externalMarks, String status){
        this.studentId = studentId;
        this.semester = semester != null ? semester : 1;
        this.subject = subject;
        this.internalMarks = internalMarks != null ? internalMarks : 0;
        this.externalMarks = externalMarks != null ? externalMarks : 0;
        this.marks = this.internalMarks + this.externalMarks;
        this.status = status != null ? status : "REGISTERED";
    } 

    public Long getResultId(){ return resultId; } 
    public Long getStudentId(){ return studentId; } 
    public Integer getSemester(){ return semester != null ? semester : 1; }
    public String getSubject(){ return subject; } 
    public Integer getMarks(){ return marks; } 
    public Integer getInternalMarks(){ return internalMarks; } 
    public Integer getExternalMarks(){ return externalMarks; } 
    public String getStatus(){ return status != null ? status : "REGISTERED"; }

    public void setStudentId(Long v){ studentId = v; } 
    public void setSemester(Integer v){ semester = v; }
    public void setSubject(String v){ subject = v; } 
    public void setMarks(Integer v){ marks = v; } 
    public void setInternalMarks(Integer v){ internalMarks = v; } 
    public void setExternalMarks(Integer v){ externalMarks = v; } 
    public void setStatus(String v){ status = v; }

    public void setMarksBreakdown(Integer internalMarks, Integer externalMarks){
        this.internalMarks = internalMarks;
        this.externalMarks = externalMarks;
        this.marks = (internalMarks != null ? internalMarks : 0) + (externalMarks != null ? externalMarks : 0);
    } 

    public String getGrade(){
        if ("NOT_REGISTERED".equalsIgnoreCase(status)) return "N/A";
        int m = marks != null ? marks : 0;
        return m >= 90 ? "A+" : m >= 80 ? "A" : m >= 70 ? "B" : m >= 60 ? "C" : m >= 50 ? "D" : "F";
    } 
}
