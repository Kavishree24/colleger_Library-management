package com.College_Library_management.controller;

import com.College_Library_management.dto.DepartmentDTO;
import com.College_Library_management.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
public class DepartmentController {

    private final DepartmentService departmentService;
    @PostMapping("/department")
    public ResponseEntity<DepartmentDTO> add(@Valid @RequestBody DepartmentDTO departmentDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.add(departmentDTO));
    }
    @PutMapping("/department/{id}")
    public ResponseEntity<DepartmentDTO> update(@PathVariable Long id,@Valid @RequestBody DepartmentDTO departmentDTO){
        return ResponseEntity.ok(departmentService.update(id, departmentDTO));
    }
    @GetMapping("/department/{id}")
    public ResponseEntity<DepartmentDTO> get(@PathVariable Long id){
        return ResponseEntity.ok(departmentService.get(id));
    }
    @DeleteMapping("/department/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        departmentService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @GetMapping("/department")
    public ResponseEntity<List<DepartmentDTO>> getAll(){
        return ResponseEntity.ok(departmentService.getAll());
    }



}
