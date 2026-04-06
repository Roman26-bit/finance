package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRequestDto {
    @NotBlank(message = "user name cannot be null")
    private String username;

    @NotBlank(message = "userId cannot be null")
    private String userId;

    @NotBlank(message = "email cannot be null")
    private String email;

    @NotBlank(message = "password cannot be null")
    private String password;

    @NotBlank(message = "status cannot be null")
    private String status;

    @NotBlank(message = "role cannot be null")
    private String role;
}
