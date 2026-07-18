package com.useraccount.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
public class CreateStudentRequest {

    private String userName;
    private String enrollmentNo;
    private String departmentCode;
    private Integer yearOfStudy;
    private LocalDate dob;
    private Date startDate;
    private Date endDate;
}
