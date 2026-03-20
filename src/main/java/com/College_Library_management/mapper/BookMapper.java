package com.College_Library_management.mapper;

import com.College_Library_management.dto.BookDTO;
import com.College_Library_management.entity.BookEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookMapper {

    private final ModelMapper modelMapper;

    public BookEntity dtoToEntity(BookDTO bookDTO){
        return modelMapper.map(bookDTO, BookEntity.class);
    }

    public BookDTO entityToDto(BookEntity bookEntity){
        return modelMapper.map(bookEntity, BookDTO.class);
    }
}
