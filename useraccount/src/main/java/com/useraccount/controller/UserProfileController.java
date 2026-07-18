package com.useraccount.controller;

import com.useraccount.request.RefreshTokenRequest;
import com.useraccount.request.UpdateUserProfileRequest;
import com.useraccount.request.UserLoginRequest;
import com.useraccount.request.UserProfileRequest;
import com.useraccount.response.DataEnvelop;
import com.useraccount.response.Response;
import com.useraccount.service.UserProfileServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

import static com.useraccount.util.ApplicationCanstants.*;

@RestController()
@RequestMapping(USER_BASE_URL)
public class    UserProfileController {

    @Autowired
    private UserProfileServiceImpl userService;

    @PostMapping(USER_LOGIN_URL)
    public ResponseEntity<Response> login(@RequestBody UserLoginRequest userLoginRequest, HttpServletRequest request) {

        final Response applicationResponse = Response.status(RESPONSE_STATUS_SUCCESS, HttpStatus.OK.value(),
                "User Login Successfully", request.getRequestURL().toString());
        DataEnvelop response =  userService.verify(userLoginRequest);
        final Set<DataEnvelop> dataSet = new HashSet<DataEnvelop>();
        dataSet.add(response);

        applicationResponse.setData(dataSet);
        return ResponseEntity.status(HttpStatus.OK).body(applicationResponse);
    }

    @PostMapping(value = USER_PROFILE_URL)
    public ResponseEntity<Response> register(@RequestBody final UserProfileRequest userProfileRequest, final HttpServletRequest request) {

        final Response applicationResponse = Response.status(RESPONSE_STATUS_SUCCESS, HttpStatus.CREATED.value(),
                "User Register Successfully", request.getRequestURL().toString());
        final DataEnvelop response = userService.registerUser(userProfileRequest);

        final Set<DataEnvelop> dataSet = new HashSet<>();
        dataSet.add(response);

        applicationResponse.setData(dataSet);
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationResponse);
    }

    @PostMapping(USER_REFRESH_TOKEN_URL)
    public ResponseEntity<Response> register(@RequestBody final RefreshTokenRequest refreshTokenRequest, final HttpServletRequest request) {

        final Response applicationResponse = Response.status(RESPONSE_STATUS_SUCCESS, HttpStatus.OK.value(),
                "User Register Successfully", request.getRequestURL().toString());
        final DataEnvelop response = userService.refreshToken(refreshTokenRequest);

        final Set<DataEnvelop> dataSet = new HashSet<>();
        dataSet.add(response);

        applicationResponse.setData(dataSet);
        return ResponseEntity.status(HttpStatus.OK).body(applicationResponse);
    }

    @GetMapping(GET_USER_PROFILE_URL)
    public ResponseEntity<Response> getUserProfile(@PathVariable ("userName") final String userName, final HttpServletRequest request) {

        final Response applicationResponse = Response.status(RESPONSE_STATUS_SUCCESS, HttpStatus.OK.value(),
                "Get User Profile Successfully", request.getRequestURL().toString());
        final DataEnvelop response = userService.getUserProfileByUserName(userName);

        final Set<DataEnvelop> dataSet = new HashSet<>();
        dataSet.add(response);

        applicationResponse.setData(dataSet);
        return ResponseEntity.status(HttpStatus.OK).body(applicationResponse);
    }

    @PutMapping(UPDATE_USER_PROFILE_URL)
    public ResponseEntity<Response> updateUserProfile(@PathVariable final String userName, @RequestBody final UpdateUserProfileRequest updateUserProfileRequest, final HttpServletRequest request) {

        final Response applicationResponse = Response.status(RESPONSE_STATUS_SUCCESS, HttpStatus.OK.value(),
                "Update User Profile Successfully", request.getRequestURL().toString());

        final DataEnvelop response = userService.updateUserProfile(userName,updateUserProfileRequest);

        final Set<DataEnvelop> dataSet = new HashSet<>();
        dataSet.add(response);

        applicationResponse.setData(dataSet);
        return ResponseEntity.status(HttpStatus.OK).body(applicationResponse);
    }







}
