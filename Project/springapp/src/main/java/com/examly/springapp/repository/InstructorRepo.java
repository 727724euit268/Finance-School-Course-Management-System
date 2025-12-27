package com.examly.springapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Instructor;
import java.util.List;

@Repository
public interface InstructorRepo extends JpaRepository<Instructor, Long> {
    Page<Instructor> findAll(Pageable pageable);
    List<Instructor> findBySpecialization(String specialization);
}
