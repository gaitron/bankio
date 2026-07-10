package dev.java.BankDemo.service;

import dev.java.BankDemo.model.LoginRequest;
import dev.java.BankDemo.model.User;
import dev.java.BankDemo.repository.UserRepository;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public String createUser(User user) {

        if (userRepository.existsByCpf(user.getCpf())) {
            throw new RuntimeException("This cpf already exist.");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("This email already exist");
        }

        userRepository.save(user);
        return "usuario cadastrado com sucesso, id:" + user.getId();
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User updateUser(Long id, User userUpdate) {

        try {
            User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("user is not found"));

            user.setUserName(userUpdate.getUserName());
            user.setDateOfBirth(userUpdate.getDateOfBirth());
            user.setEmail(userUpdate.getEmail());
            user.setCpf(userUpdate.getCpf());
            user.setPassword(userUpdate.getPassword());

            return userRepository.save(user);

        } catch (IllegalStateException e) {
            throw new RuntimeException("invalid user data " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Error saving user", e);
        }
    }

    public String deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("erro"));
        userRepository.delete(user);
        return "usuario deletado com sucesso, id:" + id;
    }

    public String loginUser(LoginRequest loginRequest) {
        User user = userRepository.findByCpf(loginRequest.getCpf());

        if (user == null) throw new RuntimeException("Usuário não encontrado");

        if (!user.getPassword().equals(loginRequest.getPassword())) throw new RuntimeException("Senha incorreta");

        return jwtService.generateToken(user.getCpf());
    }

    public User getMe(String authentication) {
        String token = authentication.replace("Bearer ", "");

        String cpf = jwtService.getUserFromToken(token);

        System.out.println(cpf);

        User user = userRepository.findByCpf(cpf);

        System.out.println(user);

        return user;
    }
}
