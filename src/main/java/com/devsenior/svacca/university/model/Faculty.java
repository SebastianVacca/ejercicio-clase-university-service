package com.devsenior.svacca.university.model;

public class Faculty {
    private String name;
    private String address;
    private Long code;

    
    public Faculty() {
    }

    public Faculty(String name, String address, Long code) {
        this.name = name;
        this.address = address;
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
    }

    

    
}
