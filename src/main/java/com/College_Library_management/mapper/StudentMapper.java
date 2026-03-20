package com.College_Library_management.mapper;

import com.College_Library_management.dto.StudentDTO;
import com.College_Library_management.entity.StudentEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StudentMapper {

    private final ModelMapper modelMapper;

    public StudentEntity dtoToEntity(StudentDTO studentDTO){
        return modelMapper.map(studentDTO , StudentEntity.class);
    }

    public StudentDTO entityToDTO(StudentEntity studentEntity){
        return modelMapper.map(studentEntity , StudentDTO.class);
    }
}
