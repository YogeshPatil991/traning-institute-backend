package com.useraccount.service;

import com.useraccount.entity.RefreshToken;
import com.useraccount.entity.Users;

public interface RefreshTokenService {

    String createRefreshToken(final Users users);

    RefreshToken validateAndGetToken(final String token);

    void invalidate(final String token);
}
