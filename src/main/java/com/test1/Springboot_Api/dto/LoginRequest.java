package com.test1.Springboot_Api.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor

public class LoginRequest {

    private String email;
    private String password;

}