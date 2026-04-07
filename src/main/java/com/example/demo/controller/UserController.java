package com.example.demo.controller;


import com.example.demo.dto.UserRequestDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.services.UserServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api")
public class UserController {
    private final UserServices userServices;

    @PreAuthorize("hasAnyAuthority('READ','WRITE','DELETE')")
    @PostMapping("create/user")
    public ResponseEntity<UserResponseDto> userRegistration(@Valid @RequestBody UserRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userServices.createUser(dto));
    }

    @PreAuthorize("hasAnyAuthority('READ','WRITE')")
    @GetMapping("/all/users")
    public ResponseEntity<List<UserResponseDto>> getAllUSers(){
        return new ResponseEntity<>(userServices.getAllUsers(),HttpStatus.OK);
    }

    @PreAuthorize("hasAnyAuthority('READ','WRITE','DELETE')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable  String id){
        return new ResponseEntity<>(userServices.deleteUser(id),HttpStatus.OK);
    }

    @PreAuthorize("hasAnyAuthority('READ','WRITE')")
    @GetMapping("/user/{id}")
    public ResponseEntity<UserResponseDto> getUser(@PathVariable String id){
        return new ResponseEntity<>(userServices.getUserById(id),HttpStatus.OK);
    }
}
