package com.College_Library_management.mapper;

import com.College_Library_management.dto.DepartmentDTO;
import com.College_Library_management.entity.DepartmentEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DepartmentMapper {
    private final ModelMapper modelMapper;
    public DepartmentEntity dtoToEntity(DepartmentDTO departmentDTO){
        return modelMapper.map(departmentDTO, DepartmentEntity.class);
    }

    public DepartmentDTO EntityToDto(DepartmentEntity departmentEntity){
        return modelMapper.map(departmentEntity, DepartmentDTO.class);
    }

}
