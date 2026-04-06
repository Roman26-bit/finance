package com.example.demo.repo;

import com.example.demo.entity.Status;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Integer> {
    Optional<User> findByUserId(String userId);
    Optional<User> findByEmail(String email);
    List<User> findByStatus(Status status);
}
