package com.College_Library_management.controller;

import com.College_Library_management.dto.BorrowDTO;
import com.College_Library_management.service.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class BorrowController {

    private final BorrowService borrowService;

    @PostMapping("/borrow")
    public ResponseEntity<BorrowDTO> add(@RequestBody BorrowDTO borrowDTO){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(borrowService.add(borrowDTO));
    }

    @GetMapping("/borrow/{id}")
    public ResponseEntity<BorrowDTO> get(@PathVariable Long id){
        return ResponseEntity.ok(borrowService.get(id));
    }

    @PutMapping("/borrow/{id}")
    public ResponseEntity<BorrowDTO> update(@PathVariable Long id , @RequestBody BorrowDTO borrowDTO){
        return ResponseEntity.ok(borrowService.update(id, borrowDTO));
    }

    @DeleteMapping("/borrow/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        borrowService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/borrow")
    public ResponseEntity<List<BorrowDTO>> getAll(){
        return ResponseEntity.ok(borrowService.getAll());
    }
}