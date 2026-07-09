package dev.java.BankDemo.controller;

import dev.java.BankDemo.model.LoginRequest;
import dev.java.BankDemo.model.User;
import dev.java.BankDemo.service.UserService;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping()
    public String CreateUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @PostMapping("/login")
    public String LoginUser(@RequestBody LoginRequest loginRequest) {
        return userService.loginUser(loginRequest);
    }

    @GetMapping()
    public List<User> GetUser() {
        return userService.getUsers();
    }

    @GetMapping("/me")
    public User me(@RequestHeader("Authorization") String authorization){
        return userService.getMe(authorization);
    };

    @PutMapping("/{id}")
    public User UpdateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public String DeleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }
}
