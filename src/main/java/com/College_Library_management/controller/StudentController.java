package com.College_Library_management.controller;

import com.College_Library_management.dto.StudentDTO;
import com.College_Library_management.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PostMapping("/student")
    public ResponseEntity<StudentDTO> add (@Valid @RequestBody StudentDTO studentDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.add(studentDTO));
    }
    @GetMapping("/student/{id}")
    public ResponseEntity<StudentDTO> getById(@PathVariable Long id){
        return ResponseEntity.ok(studentService.getById(id));
    }
    @PutMapping("/student/{id}")
    public ResponseEntity<StudentDTO> updateById(@PathVariable Long id, @Valid @RequestBody StudentDTO studentDTO){
        return ResponseEntity.ok(studentService.updateById(id, studentDTO));
    }
    @DeleteMapping("/student/{id}")
    public ResponseEntity<StudentDTO> deleteById(@PathVariable Long id){
        studentService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @GetMapping("/student")
    public ResponseEntity<List<StudentDTO>> getAll(){
        return ResponseEntity.ok(studentService.getAll());
    }
}
