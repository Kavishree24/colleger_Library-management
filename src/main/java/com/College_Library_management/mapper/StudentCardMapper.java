package com.College_Library_management.mapper;

import com.College_Library_management.dto.StudentCardDTO;
import com.College_Library_management.entity.StudentCardEntity;
import com.College_Library_management.entity.StudentEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StudentCardMapper {

    private final ModelMapper modelMapper;

    public StudentCardEntity dtoToEntity (StudentCardDTO studentCardDTO){
        return modelMapper.map(studentCardDTO , StudentCardEntity.class);
    }

    public StudentCardDTO entityToDTO(StudentCardEntity studentCardEntity){
        return modelMapper.map(studentCardEntity , StudentCardDTO.class);
    }
}
