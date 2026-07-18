package com.useraccount.service;

import com.useraccount.entity.Department;
import com.useraccount.entity.Student;
import com.useraccount.entity.Users;
import com.useraccount.exception.DepartmentNotFoundException;
import com.useraccount.exception.UserAlreadyExistException;
import com.useraccount.exception.UserNotFoundException;
import com.useraccount.repository.DepartmentRepository;
import com.useraccount.repository.StudentRepository;
import com.useraccount.repository.UserRepository;
import com.useraccount.request.CreateStudentRequest;
import com.useraccount.response.DataEnvelop;
import com.useraccount.response.StudentResponse;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public StudentResponse createStudent(CreateStudentRequest request) {

        Users user = userRepository.findByUserName(request.getUserName());

        if (user == null) {
            throw new UserNotFoundException("User not found");
        }

        Department department = departmentRepository.findByCode(request.getDepartmentCode())
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found"));

        System.out.println(department);
        studentRepository.findByUserId(user.getId())
                .ifPresent(s -> {
                    throw new UserAlreadyExistException("Student already exists for this user");
                });

        Student student = new Student();
        student.setUser(user);
        student.setEnrollmentNo(request.getEnrollmentNo());
        student.setDepartment(department);
        student.setYearOfStudy(request.getYearOfStudy());
        student.setDob(request.getDob());
        student.setStartDate(request.getStartDate());
        student.setEndDate(request.getEndDate());

        Student saved = studentRepository.save(student);

        return mapToResponse(saved);
    }

    public DataEnvelop getStudentById(Long userId) {

        Student student = studentRepository.findByUserId(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        return mapToResponse(student);
    }

    private StudentResponse mapToResponse(Student student) {
        return StudentResponse.builder()
                .studentId(student.getId())
                .userId(student.getUser().getId())
                .enrollmentNo(student.getEnrollmentNo())
                .departmentCode(student.getDepartment().getCode())
                .yearOfStudy(student.getYearOfStudy())
                .dob(student.getDob())
                .startDate(student.getStartDate())
                .endDate(student.getEndDate())
                .build();
    }
}
