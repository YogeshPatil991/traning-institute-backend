package com.useraccount.service;

import com.useraccount.repository.RoleRepository;
import com.useraccount.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BaseService {

    @Autowired
    protected UserRepository userRepository;

    @Autowired
    protected BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    protected AuthenticationManager authenticationManager;

    @Autowired
    protected JwtService jwtService;

    @Autowired
    protected ModelMapper modelMapper;

    @Autowired
    protected RefreshTokenService refreshTokenService;

    @Autowired
    protected RoleRepository roleRepository;
}
