package com.useraccount.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@Builder
public class StudentResponse implements DataEnvelop {

    private Long studentId;
    private Long userId;
    private String enrollmentNo;
    private String departmentCode;
    private Integer yearOfStudy;
    private LocalDate dob;
    private Date startDate;
    private Date endDate;
}
