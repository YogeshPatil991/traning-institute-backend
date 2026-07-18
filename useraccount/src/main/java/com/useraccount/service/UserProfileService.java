package com.useraccount.service;

import com.useraccount.request.RefreshTokenRequest;
import com.useraccount.request.UpdateUserProfileRequest;
import com.useraccount.request.UserLoginRequest;
import com.useraccount.request.UserProfileRequest;
import com.useraccount.response.DataEnvelop;
import com.useraccount.response.UserLoginResponse;
import com.useraccount.response.UserProfileResponse;

public interface UserProfileService {

    public DataEnvelop registerUser(final UserProfileRequest userProfileRequest);

    public DataEnvelop verify(final UserLoginRequest userLoginRequest);

    public UserLoginResponse refreshToken(final RefreshTokenRequest request);

    public UserProfileResponse getUserProfileByUserName(final String username);

    public UserProfileResponse updateUserProfile(final String userName,final UpdateUserProfileRequest updateUserProfileRequest);

}
