package com.useraccount.util;

public interface ApplicationCanstants {


    public static final String RESPONSE_STATUS_SUCCESS = "success";
    public static final String RESPONSE_STATUS_FAILURE = "failure";
    public static final String RESPONSE_STATUS_ERROR = "error";

    public static final String USER_PROFILE_URL = "/register";
    public static final String USER_BASE_URL = "/api/user";
    public static final String USER_LOGIN_URL = "/login";
    public static final String USER_REFRESH_TOKEN_URL = "/refresh/token";
    public static final String GET_USER_PROFILE_URL = "/profile/{userName}";
    public static final String UPDATE_USER_PROFILE_URL = "/profile/{userName}/update";
    public static final String BASE_STUDENT_URL = "/api/students";
}
