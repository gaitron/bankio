package dev.java.BankDemo.service;

import dev.java.BankDemo.model.User;
import dev.java.BankDemo.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String createUser(User user) {
        userRepository.save(user);
        return "usuario cadastrado com sucesso";
    }

    public User getUser(Long id) {
        return userRepository.getById(id);
    }
}
