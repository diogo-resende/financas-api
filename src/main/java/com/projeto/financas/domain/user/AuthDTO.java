package com.projeto.financas.domain.user;

public class AuthDTO {

    public record LoginRequest(
            String email,
            String password
    ) {}

    public record LoginResponse(
            String token,
            String name,
            String email
    ) {}
}