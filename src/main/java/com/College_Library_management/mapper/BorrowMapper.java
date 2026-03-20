package com.College_Library_management.mapper;

import com.College_Library_management.dto.BorrowDTO;
import com.College_Library_management.entity.BorrowEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BorrowMapper {

    private final ModelMapper modelMapper;

    public BorrowEntity dtoToEntity(BorrowDTO borrowDTO){
        return  modelMapper.map(borrowDTO, BorrowEntity.class);
    }

    public BorrowDTO entityToDto(BorrowEntity borrowEntity){
        return  modelMapper.map(borrowEntity,BorrowDTO.class);
    }
}
