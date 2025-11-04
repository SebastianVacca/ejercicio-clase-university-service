package com.devsenior.svacca.university.model;

public class Program {
    private String name;
    private Faculty faculty;
    private Long code;
    private ProgramType type;
    private Boolean active;

    public Program() {
    }
 
    public Program(String name, Faculty faculty, Long code, ProgramType type, Boolean active) {
        this.name = name;
        this.faculty = faculty;
        this.code = code;
        this.type = type;
        this.active = active;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
    }

    public ProgramType getType() {
        return type;
    }

    public void setType(ProgramType type) {
        this.type = type;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    
    

    
}
