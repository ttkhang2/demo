package com.example.demo.controller;

import com.example.demo.model.dto.StudentDto;
import com.example.demo.service.StudentService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

	private final StudentService studentService;

	@GetMapping("/hi")
//    @PreAuthorize("hasRole('ROLE_ADMIN')")
	public String hi(HttpServletRequest httpServletRequest){
		var auth = SecurityContextHolder.getContext().getAuthentication();
		System.out.println("Auth in controller: " + auth);
		return "hi";
	}

	@PostMapping
	public ResponseEntity<StudentDto> create(@RequestBody StudentDto studentDto) {
		StudentDto created = studentService.createStudent(studentDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	@GetMapping({"/{id}"})
	public ResponseEntity<StudentDto> getById(@PathVariable Long id) {
		StudentDto student = studentService.getStudent(id);
		if (student == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(student);
	}

	@PutMapping({"/{id}"})
	public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody StudentDto studentDto) {
		studentDto.setId(id);
		studentService.updateStudent(studentDto);
		return ResponseEntity.noContent().build();
	}

	@DeleteMapping({"/{id}"})
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		StudentDto studentDto = new StudentDto();
		studentDto.setId(id);
		studentService.deleteStudent(studentDto);
		return ResponseEntity.noContent().build();
	}

}
