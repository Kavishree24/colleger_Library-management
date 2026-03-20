package com.College_Library_management.service;

import com.College_Library_management.dto.DepartmentDTO;
import com.College_Library_management.entity.DepartmentEntity;
import com.College_Library_management.mapper.DepartmentMapper;
import com.College_Library_management.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentMapper departmentMapper;
    private final DepartmentRepository departmentRepository;

    public DepartmentDTO add(DepartmentDTO departmentDTO){
        if (departmentRepository.existsByDepartmentName(departmentDTO.getDepartmentName())){
            throw  new ResponseStatusException(HttpStatus.BAD_REQUEST,"Department already exists");
        }
        DepartmentEntity departmentEntity = departmentMapper.dtoToEntity(departmentDTO);
        DepartmentEntity savedEntity =  departmentRepository.save(departmentEntity);
        return departmentMapper.EntityToDto(savedEntity);
    }

    public DepartmentDTO update(Long id , DepartmentDTO departmentDTO){
        DepartmentEntity departmentEntity = departmentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        if(departmentRepository.existsByDepartmentNameAndIdNot(departmentDTO.getDepartmentName(),id)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Department already exists");
        }
        departmentEntity.setDepartmentName(departmentDTO.getDepartmentName());
        DepartmentEntity savedEntity =  departmentRepository.save(departmentEntity);
        return departmentMapper.EntityToDto(savedEntity);
    }

    public DepartmentDTO get(Long id){
        DepartmentEntity departmentEntity = departmentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        return departmentMapper.EntityToDto(departmentEntity);
    }

    public List<DepartmentDTO> getAll(){
        List<DepartmentEntity> departmentEntity = departmentRepository.findAll();
        List<DepartmentDTO> departmentDTOS = new ArrayList<>();
        for(DepartmentEntity departmentEntity1 : departmentEntity){
            DepartmentDTO departmentDTO = departmentMapper.EntityToDto(departmentEntity1);
            departmentDTOS.add(departmentDTO);
        }
        return departmentDTOS;
    }

    public void delete(Long id){
        DepartmentEntity departmentEntity = departmentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        departmentRepository.delete(departmentEntity);
    }
}
