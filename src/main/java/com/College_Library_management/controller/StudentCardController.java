package com.College_Library_management.controller;

import com.College_Library_management.dto.StudentCardDTO;
import com.College_Library_management.service.StudentCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class StudentCardController {

    private final StudentCardService studentCardService;

    @PostMapping("/studentCard")
    public ResponseEntity<StudentCardDTO> add(@RequestBody StudentCardDTO studentCardDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentCardService.add(studentCardDTO));
    }

    @GetMapping("/studentCard/{id}")
    public ResponseEntity<StudentCardDTO> getById(@PathVariable Long id){
        return ResponseEntity.ok(studentCardService.getById(id));
    }

    @PutMapping("/studentCard/{id}")
    public ResponseEntity<StudentCardDTO> updateById(  @PathVariable Long id, @RequestBody StudentCardDTO studentCardDTO){
        return ResponseEntity.ok(studentCardService.updateById(id, studentCardDTO));
    }

    @DeleteMapping("/studentCard/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        studentCardService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/studentCard")
    public ResponseEntity<List<StudentCardDTO>> getAll(){
        return ResponseEntity.ok(studentCardService.getAll());
    }

}
