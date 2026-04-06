package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.aspectj.bridge.IMessage;

@Data
public class LoginRequestDto {
    @NotBlank(message = "please provide the userId")
    private String userId;
    @NotBlank(message = "please provide the password")
    private String password;

}
