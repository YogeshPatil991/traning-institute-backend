package com.useraccount.service;

import com.useraccount.aspect.Loggable;
import com.useraccount.entity.RefreshToken;
import com.useraccount.entity.Role;
import com.useraccount.entity.Users;
import com.useraccount.exception.AuthenticationException;
import com.useraccount.exception.RoleNotFoundException;
import com.useraccount.exception.UserNotFoundException;
import com.useraccount.request.RefreshTokenRequest;
import com.useraccount.request.UpdateUserProfileRequest;
import com.useraccount.request.UserLoginRequest;
import com.useraccount.request.UserProfileRequest;
import com.useraccount.response.DataEnvelop;
import com.useraccount.response.UserLoginResponse;
import com.useraccount.response.UserProfileResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Service
public class UserProfileServiceImpl extends BaseService implements UserProfileService {

    private final Logger LOGGER = LoggerFactory.getLogger(UserProfileServiceImpl.class);

    @Override
    @Loggable
    public DataEnvelop registerUser(final UserProfileRequest userProfileRequest) {
        // covert user profile request to users entity
        Users users = modelMapper.map(userProfileRequest, Users.class);

        Set<Role> roleSet = new HashSet<>();
        Role role = roleRepository.findByRoleName(userProfileRequest.getRole())
                .orElseThrow(() -> new RoleNotFoundException("Role not found for : " +  userProfileRequest.getRole()));
        roleSet.add(role);
        users.setRoles(roleSet);
        users.setPassword(bCryptPasswordEncoder.encode(userProfileRequest.getPassword()));
        //save user in DB
        users = userRepository.save(users);

        LOGGER.info("User saved in DB Successfully {}", users);
        return modelMapper.map(users, UserProfileResponse.class);
    }

    @Override
    @Loggable
    public DataEnvelop verify(final UserLoginRequest userLoginRequest) {

        final UserLoginResponse userLoginResponse = new UserLoginResponse();

        // 1. Get user by its user name and validate
        final Users users = userRepository.findByUserName(userLoginRequest.getUsername());
        final String password = bCryptPasswordEncoder.encode(userLoginRequest.getPassword());
        if (!bCryptPasswordEncoder.matches(userLoginRequest.getPassword(), users.getPassword())) {
            throw new AuthenticationException("Invalid credentials");
        }

        final Authentication authentication =
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userLoginRequest.getUsername(),
                        userLoginRequest.getPassword()));

        String accessToken = null;
        if (authentication.isAuthenticated()) {
            accessToken = jwtService.generateToken(userLoginRequest.getUsername());
        }

        // 2. create refresh token
        final String refreshToken = refreshTokenService.createRefreshToken(users);

        users.setLastLoginTime(LocalDateTime.now());

        // 3. save user into DB with last login time
        userRepository.save(users);

        LOGGER.info("User saved in DB with last login time Successfully {}", users);
        return buildLoginResponse(users, accessToken, refreshToken);
    }

    @Override
    @Loggable
    public UserLoginResponse refreshToken(final RefreshTokenRequest request) {

        // 1. validate refresh token
        final RefreshToken refreshToken = refreshTokenService
                .validateAndGetToken(request.getRefreshToken());

        // 2. Generate new jwt token
        final String newAccessToken =
                jwtService.generateToken(refreshToken.getUsers().getUserName());

        LOGGER.info("Successfully refreshed token for  {}", refreshToken.getUsers().getUserName());
        return buildLoginResponse(
                refreshToken.getUsers(),
                newAccessToken,
                refreshToken.getToken()
        );
    }

    @Override
    @Loggable
    public UserProfileResponse getUserProfileByUserName(final String username) {

        // 1. get users by user_name
        Users users = userRepository.findByUserName(username);
        if (users == null) {
            throw new UserNotFoundException(HttpStatus.NOT_FOUND.value(),
                    String.format("User not found for username '%S' ", username));
        }
        LOGGER.info("Get  UserProfile By UserName Successfully {}", users.getUserName());
        return modelMapper.map(users, UserProfileResponse.class);
    }

    @Override
    @Loggable
    public UserProfileResponse updateUserProfile(final String userName, final UpdateUserProfileRequest updateUserProfileRequest) {

        // 1. find user by username
        Users users = userRepository.findByUserName(userName);
        if (users == null) {
            throw new UserNotFoundException(HttpStatus.NOT_FOUND.value(),
                    String.format("User not found for username '%S' ", userName));
        }

        if (Objects.nonNull(updateUserProfileRequest.getEmail())) {
            users.setEmail(updateUserProfileRequest.getEmail());
        }
        if (Objects.nonNull(updateUserProfileRequest.getFirstName())) {
            users.setFirstName(updateUserProfileRequest.getFirstName());
        }
        if (Objects.nonNull(updateUserProfileRequest.getLastName())) {
            users.setLastName(updateUserProfileRequest.getLastName());
        }
        if (Objects.nonNull(updateUserProfileRequest.getPhoneNumber())) {
            users.setPhoneNumber(updateUserProfileRequest.getPhoneNumber());
        }
        userRepository.save(users);
        return modelMapper.map(users, UserProfileResponse.class);
    }

    private UserLoginResponse buildLoginResponse(final Users users, final String accessToken,
                                                 final String refreshToken) {

        return UserLoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .expriesIn(jwtService.getExpiryInSeconds())
                .userId(users.getId())
                .userName(users.getUserName())
                .lastLogin(users.getLastLoginTime())
                .build();
    }
}