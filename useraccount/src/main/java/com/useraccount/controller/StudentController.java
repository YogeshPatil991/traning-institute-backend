package com.useraccount.controller;

import com.useraccount.request.CreateStudentRequest;
import com.useraccount.response.DataEnvelop;
import com.useraccount.response.Response;
import com.useraccount.service.StudentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

import static com.useraccount.util.ApplicationCanstants.BASE_STUDENT_URL;
import static com.useraccount.util.ApplicationCanstants.RESPONSE_STATUS_SUCCESS;

@RestController
@RequestMapping(BASE_STUDENT_URL)
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<Response> createStudent(@RequestBody CreateStudentRequest createStudentRequest, final HttpServletRequest request) {


        final Response applicationResponse = Response.status(RESPONSE_STATUS_SUCCESS, HttpStatus.CREATED.value(),
                "Student Created Successfully", request.getRequestURL().toString());
        DataEnvelop response = studentService.createStudent(createStudentRequest);
        final Set<DataEnvelop> dataSet = new HashSet<DataEnvelop>();
        dataSet.add(response);

        applicationResponse.setData(dataSet);
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationResponse);
    }

    @GetMapping("student/{userId}")
    public ResponseEntity<Response> getStudentById(@PathVariable Long userId,  final HttpServletRequest request) {

        final Response applicationResponse = Response.status(RESPONSE_STATUS_SUCCESS, HttpStatus.CREATED.value(),
                "Student Created Successfully", request.getRequestURL().toString());
        DataEnvelop response = studentService.getStudentById(userId);
        final Set<DataEnvelop> dataSet = new HashSet<DataEnvelop>();
        dataSet.add(response);

        applicationResponse.setData(dataSet);
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationResponse);
    }

}
