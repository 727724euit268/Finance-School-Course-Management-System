package com.examly.springapp.service;

import com.examly.springapp.model.Instructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface InstructorService {
    Instructor addInstructor(Instructor instructor);
    List<Instructor> getAllInstructors();
    Instructor getInstructorById(Long id);
    Instructor updateInstructor(Long id, Instructor instructor);
    Page<Instructor> getInstructorsPaginated(Pageable pageable);
    List<Instructor> getInstructorsBySpecialization(String specialization);
}