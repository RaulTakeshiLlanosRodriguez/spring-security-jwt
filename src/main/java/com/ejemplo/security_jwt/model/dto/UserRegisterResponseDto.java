package com.ejemplo.security_jwt.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegisterResponseDto {

    private Long id;
    private String username;
    private String role;
}
