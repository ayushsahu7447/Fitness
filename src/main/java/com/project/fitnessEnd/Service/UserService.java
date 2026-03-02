package com.project.fitnessEnd.Service;

import com.project.fitnessEnd.Repositories.UserRepository;
import com.project.fitnessEnd.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User register(User user) {
        return  userRepository.save(user);
    }
}
