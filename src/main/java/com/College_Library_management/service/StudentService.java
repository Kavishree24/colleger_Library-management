package com.College_Library_management.service;

import com.College_Library_management.dto.StudentDTO;
import com.College_Library_management.entity.DepartmentEntity;
import com.College_Library_management.entity.StudentEntity;
import com.College_Library_management.mapper.StudentMapper;
import com.College_Library_management.repository.DepartmentRepository;
import com.College_Library_management.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final DepartmentRepository departmentRepository;

    public StudentDTO add(StudentDTO studentDTO){
        if(studentDTO.getEmail() != null && studentRepository.existsByEmail(studentDTO.getEmail())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Email already exists");
        }
        DepartmentEntity department = departmentRepository.findById(studentDTO.getDepartmentId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Department not found with id: " + studentDTO.getDepartmentId()));

        StudentEntity studentEntity = studentMapper.dtoToEntity(studentDTO);
        studentEntity.setDepartment(department);
        StudentEntity saved = studentRepository.save(studentEntity);
        return studentMapper.entityToDTO(saved);
    }

    public StudentDTO getById(Long id){
        StudentEntity studentEntity = studentRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "id is not found"));
        return studentMapper.entityToDTO(studentEntity);
    }

    public StudentDTO updateById(Long id , StudentDTO studentDTO){
        StudentEntity studentEntity = studentRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "id is not found"));

        if(studentDTO.getEmail() != null &&
                studentRepository.existsByEmailAndIdNot(studentDTO.getEmail(), id)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Email already exists");
        }

        DepartmentEntity department = departmentRepository.findById(studentDTO.getDepartmentId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Department not found with id: " + studentDTO.getDepartmentId()));

        studentEntity.setName(studentDTO.getName());
        studentEntity.setEmail(studentDTO.getEmail());
        studentEntity.setDepartment(department);//very important code to set the department id
        studentRepository.save(studentEntity);
        return studentMapper.entityToDTO(studentEntity);
    }

    public void deleteById(Long id){
        StudentEntity studentEntity = studentRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "id is not found"));
        studentRepository.delete(studentEntity);
    }

    public List<StudentDTO> getAll(){
        List<StudentEntity> studentEntities = studentRepository.findAll();
        List<StudentDTO> studentDTOS = new ArrayList<>();
        for(StudentEntity entity : studentEntities){
            StudentDTO studentDTO = studentMapper.entityToDTO(entity);
            studentDTOS.add(studentDTO);
        }
        return studentDTOS;
    }
}