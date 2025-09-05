package com.example.demo.service;

import com.example.demo.model.dto.StudentDto;

public interface StudentService {
    StudentDto createStudent(StudentDto studentDto);
    StudentDto getStudent(Long id);
    void updateStudent(StudentDto studentDto);
    void deleteStudent(StudentDto studentDto);
}
