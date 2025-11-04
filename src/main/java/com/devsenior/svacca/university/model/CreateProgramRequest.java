package com.devsenior.svacca.university.model;

public class CreateProgramRequest {
    private String name;
    private Long facultyCode;
    private Long code;
    private ProgramType type;
    private Boolean active;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Long getFacultyCode() {
        return facultyCode;
    }
    public void setFacultyCode(Long facultyCode) {
        this.facultyCode = facultyCode;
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
