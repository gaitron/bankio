package dev.java.BankDemo.repository;

import dev.java.BankDemo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByCpf(String cpf);

    boolean existsByCpf(String cpf);

    boolean existsByEmail(String Email);
}
