package dev.java.BankDemo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import javax.print.attribute.standard.DateTimeAtCreation;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "user_table")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long id;
    @Setter
    @Getter
    private String userName;
    @Setter
    @Getter
    private LocalDate dateOfBirth;
    @Setter
    @Getter
    @Column(nullable = false, unique = true)
    private String email;
    @Setter
    @Getter
    @Column(nullable = false, unique = true)
    private String cpf;
    @Setter
    @Getter
    private String password;
    @Getter
    private LocalDateTime createdAt = LocalDateTime.now();
}
