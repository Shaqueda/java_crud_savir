package com.sualoja.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // --- 1. Informações de Conexão ---
    // É uma boa prática manter essas informações em um arquivo de configuração,
    // mas para simplificar, vamos mantê-las aqui por enquanto.
    private static final String URL = "jdbc:mysql://localhost:3306/meubanco";
    private static final String USUARIO = "root";
    private static final String SENHA = "sua_senha_aqui"; // <-- LEMBRE-SE DE ALTERAR AQUI

    /**
     * Obtém uma conexão com o banco de dados.
     *
     * @return um objeto Connection com a conexão estabelecida.
     * @throws SQLException se ocorrer um erro ao tentar conectar.
     */
    public static Connection getConnection() throws SQLException {
        // O DriverManager tentará encontrar um driver adequado para a URL fornecida.
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
