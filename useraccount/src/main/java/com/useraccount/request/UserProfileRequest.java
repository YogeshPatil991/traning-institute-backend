package com.useraccount.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileRequest {

    @JsonProperty("first_name")
    private String firstName;
    @JsonProperty("last_name")
    private String lastName;
    @Email
    private String email;
    @JsonProperty("phone")
    @Pattern(regexp = "^[0-9]{10}$")
    private String phoneNumber;

    private String role;

    @NotNull
    private String password;

    @NotNull
    @JsonProperty("user_name")
    private String userName;

}
