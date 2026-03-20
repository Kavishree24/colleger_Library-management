package com.College_Library_management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BorrowDTO {

    private Long id;

    private Long studentId;
    private Long bookId;

    private Date borrowDate;
    private Date returnDate;
}