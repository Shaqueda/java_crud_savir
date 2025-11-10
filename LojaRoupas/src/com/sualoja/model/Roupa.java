package com.sualoja.model;

public class Roupa {
    private int id;
    private String nome;
    private String tipo;
    private double preco;
    private int quantidade;
    
    // Construtor
    public Roupa(int id, String nome, String tipo, double preco, int quantidade) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    
    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getTipo() { return tipo; }
    public double getPreco() { return preco; }
    public int getQuantidade() { return quantidade; }

    // Setters
    public void setId(int id) { this.id = id; } // <-- CORREÇÃO AQUI
    public void setNome(String nome) { this.nome = nome; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setPreco(double preco) { this.preco = preco; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
}