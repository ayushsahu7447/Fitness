package com.project.fitnessEnd.Controller;


import com.project.fitnessEnd.Service.UserService;
import com.project.fitnessEnd.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
//    public AuthController(UserService userService) {
//        this.userService = userService;
//    } -> @RequiredArgsConstuctor = which having final create Constructor


    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userService.register(user);
    }

}
