package com.example.demo.services;

import com.example.demo.dto.UserRequestDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.entity.Status;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repo.UserRepo;
import com.example.demo.security.Role;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserServices {
    private final UserRepo userRepo;
    private final UserMapper userMapper;
    private final PasswordEncoder encoder;

    private boolean validateName(String name){
        return name != null && !name.isEmpty();
    }

    public UserResponseDto createUser(UserRequestDto dto){
        User user = userMapper.toUser(dto);
        user.setRole(Role.valueOf(dto.getRole()));
        user.setStatus(Status.valueOf(dto.getStatus()));
        user.setPassword(encoder.encode(dto.getPassword()));
        if(userRepo.findByEmail(user.getEmail()).isEmpty() && userRepo.findByUserId(user.getUserId()).isEmpty()){
            return userMapper.toUserResponseDto(userRepo.save(user));
        }else {
            throw new RuntimeException("user is already present");
        }
    }

    public List<UserResponseDto> getAllUsers(){
        return userRepo.findAll()
                .stream()
                .map(userMapper::toUserResponseDto)
                .collect(Collectors.toList());
    }

    public String deleteUser(String id){
        User user = userRepo.findByUserId(id)
                .orElseThrow(() ->
                        new UsernameNotFoundException("user not found with id: " + id));
        userRepo.delete(user);
        return "user is deleted";
    }

    public UserResponseDto getUserById(String id){
        User user = userRepo.findByUserId(id)
                .orElseThrow(() ->
                        new UsernameNotFoundException("user not found with id: " + id));
        return userMapper.toUserResponseDto(user);
    }

    public void updateStatus(User user){
        userRepo.save(user);
    }

}
