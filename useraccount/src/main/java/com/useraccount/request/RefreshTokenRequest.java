package com.useraccount.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RefreshTokenRequest {

    @JsonProperty("refresh_token")
    private String refreshToken;

}
