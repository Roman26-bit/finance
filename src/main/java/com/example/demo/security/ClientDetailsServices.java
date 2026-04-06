package com.example.demo.security;

import com.example.demo.entity.User;
import com.example.demo.repo.UserRepo;
import lombok.AllArgsConstructor;

import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ClientDetailsServices implements UserDetailsService {
    private UserRepo repo;
    @Override
    public UserDetails loadUserByUsername(@NonNull String userId) throws UsernameNotFoundException {
        User user = repo.findByUserId(userId).orElseThrow(()->new UsernameNotFoundException("user not available"));
        return new ClientDetails(user);
    }
}
