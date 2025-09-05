package com.example.demo.service.impl;

import com.example.demo.model.dto.StudentDto;
import com.example.demo.model.entity.StudentEntity;
import com.example.demo.model.repository.StudentRepository;
import com.example.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper = new ModelMapper();

    @Override
    @Transactional
    public StudentDto createStudent(StudentDto studentDto) {
        StudentEntity studentToPersist = mapToEntity(studentDto);
        StudentEntity persistedStudent = studentRepository.save(studentToPersist);
        return mapToDto(persistedStudent);
    }

    @Override
    public StudentDto getStudent(Long id) {
        Optional<StudentEntity> studentById = studentRepository.findById(id);
        return studentById.map(this::mapToDto).orElse(null);
    }

    @Override
    @Transactional
    public void updateStudent(StudentDto studentDto) {
        if (studentDto == null || studentDto.getId() == null) {
            return;
        }
        Optional<StudentEntity> studentById = studentRepository.findById(studentDto.getId());
        if (studentById.isEmpty()) {
            return;
        }
        StudentEntity existingStudent = studentById.get();
        existingStudent.setStudentName(studentDto.getStudentName());
        studentRepository.save(existingStudent);
    }

    @Override
    @Transactional
    public void deleteStudent(StudentDto studentDto) {
        if (studentDto == null || studentDto.getId() == null) {
            return;
        }
        Optional<StudentEntity> studentById = studentRepository.findById(studentDto.getId());
        if (studentById.isEmpty()) {
            return;
        }
        studentRepository.deleteById(studentDto.getId());
    }

    private StudentDto mapToDto(StudentEntity studentEntity) {
        return modelMapper.map(studentEntity, StudentDto.class);
    }

    private StudentEntity mapToEntity(StudentDto studentDto) {
        return modelMapper.map(studentDto, StudentEntity.class);
    }
}
