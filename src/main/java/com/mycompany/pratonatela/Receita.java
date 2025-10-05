package com.mycompany.pratonatela;

import java.util.ArrayList;
import java.util.List;

public class Receita {
    private int id;
    private String nome;
    private String tipo;
    private String gosto;
    private String descricao;
    private double precoMedio;
    private double nota;
    private boolean selecionada;
    private List<IngredienteReceita> ingredientes;
    
    public Receita(int id, String nome, String tipo, String gosto, String descricao, double precoMedio, double nota) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.gosto = gosto;
        this.descricao = descricao;
        this.precoMedio = precoMedio;
        this.nota = nota;
        this.selecionada = false;
        this.ingredientes = new ArrayList<>();
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getTipo() { return tipo; }
    public String getGosto() { return gosto; }
    public String getDescricao() { return descricao; }
    public double getPrecoMedio() { return precoMedio; }
    public double getNota() { return nota; }
    public boolean isSelecionada() { return selecionada; }
    public void setSelecionada(boolean selecionada) { this.selecionada = selecionada; }
    public List<IngredienteReceita> getIngredientes() { return ingredientes; }
    public void setIngredientes(List<IngredienteReceita> ingredientes) { this.ingredientes = ingredientes; }
    public void addIngrediente(IngredienteReceita ingrediente) { this.ingredientes.add(ingrediente); }
}