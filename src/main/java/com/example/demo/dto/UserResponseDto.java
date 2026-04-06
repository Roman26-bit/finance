package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserResponseDto {

    private String id;

    private String username;

    private String userId;

    private String email;

    private String status;

    private String role;
}
