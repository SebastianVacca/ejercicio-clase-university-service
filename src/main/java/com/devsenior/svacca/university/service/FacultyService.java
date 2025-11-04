package com.devsenior.svacca.university.service;

import java.util.List;

import com.devsenior.svacca.university.model.Faculty;

public interface FacultyService {

    public List<Faculty> getAll();

    public Faculty getByCode(Long code);
    
    public Faculty save(Faculty faculty);

    public Faculty update(Long code, Faculty faculty);

    public void delete(Long code);
    
    
}
