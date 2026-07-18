package com.useraccount.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity
@Table(name = "teachers")
public class Teacher extends  BaseEntity {

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private Users user;

    @Column(nullable = false, unique = true)
    private String employeeNo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    @Column(name = "designation")
    private String designation;

    @Column(name = "joining_date")
    @Temporal(TemporalType.DATE)
    private LocalDate joiningDate;

    @Override
    public String toString() {
        return "Teacher{" +
                "user=" + user +
                ", employeeNo='" + employeeNo + '\'' +
                ", department=" + department +
                ", designation='" + designation + '\'' +
                ", joiningDate=" + joiningDate +
                '}';
    }
}
