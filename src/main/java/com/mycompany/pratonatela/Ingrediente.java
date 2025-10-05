package com.mycompany.pratonatela;

public class Ingrediente {
    private int id;
    private String nome;
    private String gosto;
    private double desconto;
    private String descricao;
    private double precoMedio;
    private double nota;
    
    public Ingrediente(int id, String nome, String gosto, double desconto, String descricao, double precoMedio, double nota) {
        this.id = id;
        this.nome = nome;
        this.gosto = gosto;
        this.desconto = desconto;
        this.descricao = descricao;
        this.precoMedio = precoMedio;
        this.nota = nota;
    }
    
    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getGosto() { return gosto; }
    public double getDesconto() { return desconto; }
    public String getDescricao() { return descricao; }
    public double getPrecoMedio() { return precoMedio; }
    public double getNota() { return nota; }
}