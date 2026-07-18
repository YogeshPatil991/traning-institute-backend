package com.useraccount.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.Date;

@Setter
@Getter
@Entity
@Table(name = "students")
@ToString
public class Student  extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private Users user;

    @Column(name = "enrollment_no", nullable = false, unique = true)
    private String enrollmentNo;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @Column(name = "year_of_study")
    private Integer yearOfStudy;

    @Column(name = "start_date")
    private Date startDate;

    @Column(name = "end_date")
    private Date endDate;

    @Column(name = "birth_of_date")
    @Temporal(TemporalType.DATE)
    private LocalDate dob;
}
