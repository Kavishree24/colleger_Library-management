package com.College_Library_management.controller;

import com.College_Library_management.dto.BookDTO;
import com.College_Library_management.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api")
@RestController
public class BookController {
    private final BookService bookService;
    @PostMapping("/books")
    public ResponseEntity<BookDTO> add(@Valid  @RequestBody BookDTO bookDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.add(bookDTO));
    }
    @PutMapping("/books/{id}")
    public ResponseEntity<BookDTO> update(@PathVariable Long id,@RequestBody BookDTO bookDTO){
        return ResponseEntity.ok(bookService.update(id, bookDTO));
    }
    @GetMapping("/books/{id}")
    public ResponseEntity<BookDTO> get(@PathVariable Long id){
        return ResponseEntity.ok(bookService.get(id));
    }
    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        bookService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @GetMapping("/books")
    public ResponseEntity<List<BookDTO>> getAll(){
        return  ResponseEntity.ok(bookService.getAll());
    }
}
