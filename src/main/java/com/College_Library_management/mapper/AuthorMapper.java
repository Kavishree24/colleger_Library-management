package com.College_Library_management.mapper;

import com.College_Library_management.dto.AuthorDTO;
import com.College_Library_management.entity.AuthorEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthorMapper {

    private final ModelMapper modelMapper;

    public AuthorEntity dtoToEntity(AuthorDTO authorDTO){
        return modelMapper.map(authorDTO, AuthorEntity.class);
    }

    public AuthorDTO entityToDto(AuthorEntity authorEntity){
        return modelMapper.map(authorEntity, AuthorDTO.class);
    }


}
