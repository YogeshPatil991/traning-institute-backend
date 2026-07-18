package com.useraccount.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginRequest {

    @JsonProperty("user_name")
    private String username;
    private String password;

}
