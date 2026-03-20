package com.College_Library_management.service;

import com.College_Library_management.dto.BorrowDTO;
import com.College_Library_management.entity.BookEntity;
import com.College_Library_management.entity.BorrowEntity;
import com.College_Library_management.entity.StudentEntity;
import com.College_Library_management.mapper.BorrowMapper;
import com.College_Library_management.repository.BookRepository;
import com.College_Library_management.repository.BorrowRepository;
import com.College_Library_management.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.Date;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class BorrowService {

    private final BorrowRepository borrowRepository;
    private final BorrowMapper borrowMapper;
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;

    public BorrowDTO add(BorrowDTO dto){

        StudentEntity student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Student not found"));

        BookEntity book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Book not found"));

        if(borrowRepository.existsByStudentIdAndBookIdAndReturnDateIsNull(
                dto.getStudentId(), dto.getBookId())){

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Book already borrowed and not returned");
        }

        BorrowEntity borrow = new BorrowEntity();
        borrow.setStudent(student);
        borrow.setBook(book);

        BorrowEntity saved = borrowRepository.save(borrow);

        BorrowDTO response = borrowMapper.entityToDto(saved);
        response.setStudentId(saved.getStudent().getId());
        response.setBookId(saved.getBook().getId());

        return response;
    }

    public BorrowDTO update(Long id, BorrowDTO dto){

        BorrowEntity borrow = borrowRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,"Id not found"));

        if(borrow.getReturnDate() != null){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Book already returned");
        }

        borrow.setReturnDate(new Date());

        BorrowEntity saved = borrowRepository.save(borrow);

        BorrowDTO response = borrowMapper.entityToDto(saved);
        response.setStudentId(saved.getStudent().getId());
        response.setBookId(saved.getBook().getId());

        return response;
    }

    public BorrowDTO get(Long id){

        BorrowEntity borrow = borrowRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,"Id not found"));

        BorrowDTO response = borrowMapper.entityToDto(borrow);
        response.setStudentId(borrow.getStudent().getId());
        response.setBookId(borrow.getBook().getId());

        return response;
    }

    public List<BorrowDTO> getAll(){

        List<BorrowDTO> list = new ArrayList<>();

        for(BorrowEntity borrow : borrowRepository.findAll()){

            BorrowDTO dto = borrowMapper.entityToDto(borrow);
            dto.setStudentId(borrow.getStudent().getId());
            dto.setBookId(borrow.getBook().getId());

            list.add(dto);
        }

        return list;
    }

    public void delete(Long id){

        BorrowEntity borrow = borrowRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,"Id not found"));

        borrowRepository.delete(borrow);
    }
}