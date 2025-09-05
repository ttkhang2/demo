package com.example.demo.model.repository;

import com.example.demo.model.dto.StudentDto;
import com.example.demo.model.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    StudentEntity findStudentEntitiesById(Long id);

}
