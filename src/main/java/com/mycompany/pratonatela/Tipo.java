package com.mycompany.pratonatela;

public class Tipo {
    private int id;
    private String nome;
    private String descricao;
    private double nota;
    
    public Tipo(int id, String nome, String descricao, double nota) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.nota = nota;
    }
    
    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public double getNota() { return nota; }
}