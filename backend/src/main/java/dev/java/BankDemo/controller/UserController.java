package dev.java.BankDemo.controller;

import dev.java.BankDemo.model.User;
import dev.java.BankDemo.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")

public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping()
    public String CreateUser(@RequestBody User user) {
        return userService.createUser(user);}

    @GetMapping("/{id}")
    public User GetUser(@PathVariable Long id){
        return userService.getUser(id);
    }
}
