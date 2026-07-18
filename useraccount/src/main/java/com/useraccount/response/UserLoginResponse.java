package com.useraccount.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserLoginResponse implements DataEnvelop{

    private String accessToken;
    private String refreshToken;
    private String tokenType;
    private Long expriesIn;
    private String userName;
    private String password;
    private String email;
    private long userId;
    private LocalDateTime lastLogin;

    public UserLoginResponse() {

    }

}
