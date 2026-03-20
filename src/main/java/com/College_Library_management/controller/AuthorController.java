package com.College_Library_management.controller;

import com.College_Library_management.dto.AuthorDTO;
import com.College_Library_management.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AuthorController {
    private final AuthorService authorService;
    @PostMapping("/author")
    public ResponseEntity<AuthorDTO> add(@Valid @RequestBody AuthorDTO authorDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(authorService.add(authorDTO));
    }
    @PutMapping("/author/{id}")
    public ResponseEntity<AuthorDTO> update(@PathVariable Long id, @RequestBody AuthorDTO authorDTO){
        return ResponseEntity.ok(authorService.update(id,authorDTO));
    }
    @GetMapping("/author/{id}")
    public ResponseEntity<AuthorDTO> get(@PathVariable Long id){
        return ResponseEntity.ok(authorService.get(id));
    }
    @GetMapping("/author")
    public ResponseEntity<List<AuthorDTO>> getAll(){
        return ResponseEntity.ok(authorService.getAll());
    }
    @DeleteMapping("/author/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        authorService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
