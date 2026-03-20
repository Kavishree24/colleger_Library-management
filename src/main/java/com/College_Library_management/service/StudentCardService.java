package com.College_Library_management.service;

import com.College_Library_management.dto.StudentCardDTO;
import com.College_Library_management.entity.StudentCardEntity;
import com.College_Library_management.entity.StudentEntity;
import com.College_Library_management.mapper.StudentCardMapper;
import com.College_Library_management.repository.StudentCardRepository;
import com.College_Library_management.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentCardService {

    private final StudentCardMapper studentCardMapper;
    private final StudentCardRepository studentCardRepository;
    private final StudentRepository studentRepository;
    public StudentCardDTO add(StudentCardDTO dto){

        StudentEntity student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Student not found"));

        if(studentCardRepository.existsByStudent_Id(dto.getStudentId())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Student already has a card");
        }

        if(studentCardRepository.existsByCardNo(dto.getCardNo())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Card number already exists");
        }

        StudentCardEntity entity = new StudentCardEntity();
        entity.setCardNo(dto.getCardNo());
        entity.setStudent(student);

        StudentCardEntity saved = studentCardRepository.save(entity);

        StudentCardDTO response = new StudentCardDTO();
        response.setId(saved.getId());
        response.setCardNo(saved.getCardNo());
        response.setIssuedDate(saved.getIssuedDate());
        response.setStudentId(saved.getStudent().getId());

        return response;
    }

    public StudentCardDTO getById(Long id){
        StudentCardEntity studentCardEntity = studentCardRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "id is not found"));
        return studentCardMapper.entityToDTO(studentCardEntity);
    }

    public StudentCardDTO updateById(Long id , StudentCardDTO studentCardDTO){
        StudentCardEntity studentCardEntity = studentCardRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "id is not found"));
        studentCardEntity.setCardNo(studentCardDTO.getCardNo());
        studentCardEntity.setIssuedDate(studentCardDTO.getIssuedDate());

        studentCardRepository.save(studentCardEntity);
        return studentCardMapper.entityToDTO(studentCardEntity);
    }

    public void deleteById(Long id){
        StudentCardEntity studentCardEntity = studentCardRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "id is not found"));
        studentCardRepository.delete(studentCardEntity);
    }

    public List<StudentCardDTO> getAll(){
        List<StudentCardEntity> studentCardEntities = studentCardRepository.findAll();
        List<StudentCardDTO> studentCardDTOS = new ArrayList<>();
        for(StudentCardEntity entity : studentCardEntities){
            StudentCardDTO studentCardDTO = studentCardMapper.entityToDTO(entity);
            studentCardDTOS.add(studentCardDTO);
        }
        return studentCardDTOS;
    }
}
