package com.sualoja.service;

import com.sualoja.model.Usuario;
import com.sualoja.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthService {

    public Usuario login(String username, String password) {
        // A consulta SQL para verificar se o usuário e a senha correspondem.
        // O uso de '?' previne SQL Injection.
        String sql = "SELECT * FROM usuarios WHERE username = ? AND password = ?";

        // Usamos um bloco 'try-with-resources' para garantir que a conexão
        // e o statement sejam fechados automaticamente, mesmo se ocorrer um erro.
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Substitui os '?' pelos valores reais de forma segura.
            pstmt.setString(1, username);
            pstmt.setString(2, password);

            // Executa a consulta
            try (ResultSet rs = pstmt.executeQuery()) {

                // Se o 'rs.next()' for verdadeiro, significa que o banco de dados
                // encontrou uma linha que corresponde ao usuário e senha.
                if (rs.next()) {
                    // Login bem-sucedido!
                    // Criamos um novo objeto Usuario com os dados do banco.
                    return new Usuario(
                        rs.getString("username"),
                        rs.getString("password")
                    );
                }
            }

        } catch (SQLException e) {
            // Se algo der errado com a conexão ou a consulta,
            // imprimimos o erro para facilitar a depuração.
            System.err.println("Erro de autenticação no banco de dados:");
            e.printStackTrace();
        }

        // Se o usuário não foi encontrado no 'if' ou se um erro ocorreu,
        // retornamos null para indicar falha no login.
        return null;
    }
}
