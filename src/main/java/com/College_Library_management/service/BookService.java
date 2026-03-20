package com.College_Library_management.service;

import com.College_Library_management.dto.BookDTO;
import com.College_Library_management.entity.AuthorEntity;
import com.College_Library_management.entity.BookEntity;
import com.College_Library_management.mapper.BookMapper;
import com.College_Library_management.repository.AuthorRepository;
import com.College_Library_management.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;

    public BookDTO add(BookDTO dto){

        BookEntity book = bookMapper.dtoToEntity(dto);

        List<AuthorEntity> authors = authorRepository.findAllById(dto.getAuthorIds());

        if(authors.size() != dto.getAuthorIds().size()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Some authors not found");
        }

        book.setAuthors(authors);

        BookEntity saved = bookRepository.save(book);

        BookDTO response = bookMapper.entityToDto(saved);

        List<Long> authorIds = new ArrayList<>();
        for(AuthorEntity author : saved.getAuthors()){
            authorIds.add(author.getId());
        }
        response.setAuthorIds(authorIds);

        return response;
    }
    public BookDTO update(Long id, BookDTO dto){

        BookEntity book = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Book not found"));

        book.setTitle(dto.getTitle());
        book.setIsbn(dto.getIsbn());

        List<AuthorEntity> authors = authorRepository.findAllById(dto.getAuthorIds());

        if(authors.size() != dto.getAuthorIds().size()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Some authors not found");
        }

        book.setAuthors(authors);

        BookEntity updated = bookRepository.save(book);

        BookDTO response = bookMapper.entityToDto(updated);

        List<Long> authorIds = new ArrayList<>();
        for(AuthorEntity author : updated.getAuthors()){
            authorIds.add(author.getId());
        }
        response.setAuthorIds(authorIds);

        return response;
    }

    public BookDTO get(Long id){

        BookEntity bookEntity = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,"Id not found"));

        BookDTO response = bookMapper.entityToDto(bookEntity);

        List<Long> authorIds = new ArrayList<>();
        for(AuthorEntity author : bookEntity.getAuthors()){
            authorIds.add(author.getId());
        }
        response.setAuthorIds(authorIds);

        return response;
    }

    public List<BookDTO> getAll(){

        List<BookEntity> bookEntities = bookRepository.findAll();
        List<BookDTO> bookDTOS = new ArrayList<>();

        for(BookEntity bookEntity : bookEntities){

            BookDTO bookDTO = bookMapper.entityToDto(bookEntity);

            List<Long> authorIds = new ArrayList<>();
            for(AuthorEntity author : bookEntity.getAuthors()){
                authorIds.add(author.getId());
            }
            bookDTO.setAuthorIds(authorIds);

            bookDTOS.add(bookDTO);
        }

        return bookDTOS;
    }

    public void delete(Long id){

        BookEntity bookEntity = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,"Id not found"));

        bookRepository.delete(bookEntity);
    }
}