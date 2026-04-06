package com.example.demo.scheduler;

import com.example.demo.entity.Status;
import com.example.demo.entity.User;
import com.example.demo.repo.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class UserStatusScheduler {

    private final UserRepo userRepo;

    // runs every 1 minute
    @Scheduled(fixedRate = 60000)
    public void deactivateUsers() {


        List<User> users = userRepo.findByStatus(Status.ACTIVE);

        long now = System.currentTimeMillis();

        for (User user : users) {

            if (user.getLoginTime() != null &&
                    user.getStatus() == Status.ACTIVE &&
                    (now - user.getLoginTime()) >= (60 * 60 * 1000)) { // 1 hour

                user.setStatus(Status.INACTIVE);
                userRepo.save(user);

                System.out.println(" User deactivated: " + user.getUserId());
            }
        }
    }
}