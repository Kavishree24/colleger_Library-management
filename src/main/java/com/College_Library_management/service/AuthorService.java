package com.College_Library_management.service;

import com.College_Library_management.dto.AuthorDTO;
import com.College_Library_management.entity.AuthorEntity;
import com.College_Library_management.mapper.AuthorMapper;
import com.College_Library_management.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {


    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    public AuthorDTO add(AuthorDTO dto){

        if(authorRepository.existsByAuthorName(dto.getAuthorName())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Author already exists");
        }

        AuthorEntity entity = authorMapper.dtoToEntity(dto);

        AuthorEntity saved = authorRepository.save(entity);

        return authorMapper.entityToDto(saved);
    }

    public AuthorDTO update(Long id, AuthorDTO dto){

        AuthorEntity entity = authorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Author not found"));

        entity.setAuthorName(dto.getAuthorName());

        if(authorRepository.existsByAuthorName(dto.getAuthorName())
                && !entity.getAuthorName().equals(dto.getAuthorName())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Author already exists");
        }

        AuthorEntity updated = authorRepository.save(entity);

        return authorMapper.entityToDto(updated);
    }


    public AuthorDTO get(Long id){
        AuthorEntity authorEntity = authorRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        return authorMapper.entityToDto(authorEntity);
    }

    public List<AuthorDTO> getAll(){
        List<AuthorEntity> authorEntity = authorRepository.findAll();
        List<AuthorDTO> authorDTOS = new ArrayList<>();

        for(AuthorEntity authorEntity1 : authorEntity){
            AuthorDTO authorDTO = authorMapper.entityToDto(authorEntity1);
            authorDTOS.add(authorDTO);
        }
        return authorDTOS;
    }

    public void delete(Long id){
        AuthorEntity authorEntity = authorRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        authorRepository.delete(authorEntity);
    }
}
