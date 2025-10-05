package com.mycompany.pratonatela;

public class Gosto {
    private int id;
    private String nome;
    private String especificacoes;
    private double nota;
    
    public Gosto(int id, String nome, String especificacoes, double nota) {
        this.id = id;
        this.nome = nome;
        this.especificacoes = especificacoes;
        this.nota = nota;
    }
    
    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEspecificacoes() { return especificacoes; }
    public double getNota() { return nota; }
}