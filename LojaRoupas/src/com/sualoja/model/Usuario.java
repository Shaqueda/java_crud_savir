package com.sualoja.model;

public class Usuario {
    private String username;
    private String password;

    // Construtor, Getters e Setters
    public Usuario(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
}