package com.sualoja.service;

import com.sualoja.model.Usuario;

public class AuthService {

    // Simula um usuário no "banco de dados"
    private final Usuario usuarioAdmin = new Usuario("admin", "123");

    public Usuario login(String username, String password) {
        if (usuarioAdmin.getUsername().equals(username) && 
            usuarioAdmin.getPassword().equals(password)) {
            return usuarioAdmin;
        }
        return null; // Falha no login
    }
}