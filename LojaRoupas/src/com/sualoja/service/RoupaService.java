package com.sualoja.service;

import com.sualoja.model.Roupa;
import com.sualoja.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoupaService {

    // Create
    public void create(Roupa roupa) {
        String sql = "INSERT INTO roupas (nome, tipo, preco, quantidade) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, roupa.getNome());
            pstmt.setString(2, roupa.getTipo());
            pstmt.setDouble(3, roupa.getPreco());
            pstmt.setInt(4, roupa.getQuantidade());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar roupa no banco de dados:");
            e.printStackTrace();
        }
    }

    // Read (All)
    public List<Roupa> readAll() {
        List<Roupa> roupas = new ArrayList<>();
        String sql = "SELECT * FROM roupas";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            // Itera sobre cada linha do resultado da consulta
            while (rs.next()) {
                Roupa roupa = new Roupa(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("tipo"),
                    rs.getDouble("preco"),
                    rs.getInt("quantidade")
                );
                roupas.add(roupa);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao ler roupas do banco de dados:");
            e.printStackTrace();
        }

        return roupas;
    }

    // Update
    public void update(Roupa roupaAtualizada) {
        String sql = "UPDATE roupas SET nome = ?, tipo = ?, preco = ?, quantidade = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, roupaAtualizada.getNome());
            pstmt.setString(2, roupaAtualizada.getTipo());
            pstmt.setDouble(3, roupaAtualizada.getPreco());
            pstmt.setInt(4, roupaAtualizada.getQuantidade());
            pstmt.setInt(5, roupaAtualizada.getId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar roupa no banco de dados:");
            e.printStackTrace();
        }
    }

    // Delete
    public void delete(int id) {
        String sql = "DELETE FROM roupas WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao deletar roupa no banco de dados:");
            e.printStackTrace();
        }
    }
}
