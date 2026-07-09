package dev.java.BankDemo.model;

import lombok.Getter;
import lombok.Setter;

public class LoginRequest {
    @Getter
    @Setter
    private String cpf;
    @Getter
    @Setter
    private String password;
}