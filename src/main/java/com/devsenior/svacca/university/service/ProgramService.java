package com.devsenior.svacca.university.service;

import java.util.List;

import com.devsenior.svacca.university.model.CreateProgramRequest;
import com.devsenior.svacca.university.model.Program;

public interface ProgramService {

    List<Program> getAllByFaculty(Long code);

    Program getByCode(Long code);

    Program create(CreateProgramRequest program);

    Program update(Long code, Program program);

    Program modify(Long code, String action);
    
}
