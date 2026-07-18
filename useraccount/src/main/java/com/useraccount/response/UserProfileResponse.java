package com.useraccount.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserProfileResponse implements DataEnvelop {

    private String userName;
    private String firstName;
    private String email;
    private String lastName;
    private String phone;
    private String address;
    private String role;

    @Override
    public String toString() {
        return "UserProfileResponse{" +
                ", name='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
