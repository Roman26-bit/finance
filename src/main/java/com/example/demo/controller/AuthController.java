package com.example.demo.controller;

import com.example.demo.dto.LoginRequestDto;
import com.example.demo.dto.LoginResponseDto;
import com.example.demo.entity.Status;
import com.example.demo.entity.User;
import com.example.demo.security.ClientDetails;
import com.example.demo.security.JwtUtils;
import com.example.demo.services.UserServices;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.authentication.AuthenticationManager;
@AllArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserServices userServices;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;


    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> adminLogin(@RequestBody LoginRequestDto dto){

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.getUserId(), dto.getPassword())
            );
            ClientDetails clientDetails = (ClientDetails) authentication.getPrincipal();
            User user = clientDetails.getUser();
            user.setStatus(Status.ACTIVE);
             user.setLoginTime(System.currentTimeMillis());
             userServices.updateStatus(user);
            String token = jwtUtils.buildToken(clientDetails.getUser().getUserId(), clientDetails.getUser().getRole());
            System.out.println(token);
            return ResponseEntity.ok(new LoginResponseDto(token));
        }
    }


