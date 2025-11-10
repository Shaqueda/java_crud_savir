package com.sualoja.service;

import com.sualoja.model.Roupa;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RoupaService {
    
    private final List<Roupa> database = new ArrayList<>();
    private int proximoId = 1;

    // Dados de exemplo
    public RoupaService() {
        create(new Roupa(0, "Camiseta Básica", "Camiseta", 49.90, 50));
        create(new Roupa(0, "Calça Jeans", "Calça", 119.90, 30));
    }

    // Create
    public void create(Roupa roupa) {
        roupa.setId(proximoId++); // Define um ID e incrementa
        database.add(roupa);
    }

    // Read (All)
    public List<Roupa> readAll() {
        return database;
    }

    // Read (by Id) - Útil para o update
    public Optional<Roupa> readById(int id) {
        return database.stream().filter(r -> r.getId() == id).findFirst();
    }

    // Update
    public void update(Roupa roupaAtualizada) {
        Optional<Roupa> optionalRoupa = readById(roupaAtualizada.getId());
        if (optionalRoupa.isPresent()) {
            Roupa roupaExistente = optionalRoupa.get();
            roupaExistente.setNome(roupaAtualizada.getNome());
            roupaExistente.setTipo(roupaAtualizada.getTipo());
            roupaExistente.setPreco(roupaAtualizada.getPreco());
            roupaExistente.setQuantidade(roupaAtualizada.getQuantidade());
        }
    }

    // Delete
    public void delete(int id) {
        database.removeIf(r -> r.getId() == id);
    }
}