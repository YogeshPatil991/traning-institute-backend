package com.useraccount.service;

import com.useraccount.entity.RefreshToken;
import com.useraccount.entity.Users;
import com.useraccount.exception.AuthenticationException;
import com.useraccount.repository.RefreshTokenRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final static Logger LOGGER = LoggerFactory.getLogger(RefreshTokenServiceImpl.class);

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Override
    public String createRefreshToken(final Users users) {

        // 1. create refresh token
       final RefreshToken refreshToken = RefreshToken.builder()
                .token(UUID.randomUUID().toString())
                .users(users)
                .expiryDate(LocalDateTime.now().plusDays(7))
                .build();

        refreshTokenRepository.save(refreshToken);

        LOGGER.info("RefreshToken created for {} ", users.getUserName());

        return refreshToken.getToken();
    }

    @Override
    public RefreshToken validateAndGetToken(final String token) {

        // 1. find refresh token by token
        final RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new AuthenticationException("Invalid refresh token"));

        // 2. validate refresh token
        if (refreshToken.isRevoked()) {
            throw new AuthenticationException("Refresh token is revoked");
        }

        if (refreshToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new AuthenticationException("Refresh token expired");
        }

        LOGGER.info("Refresh token successfully validate for {} ", refreshToken.getUsers().getUserName());
        return refreshToken;
    }

    @Override
    public void invalidate(final String token) {
        // 1. invalidate refresh token
        refreshTokenRepository.deleteByToken(token);
    }
}
