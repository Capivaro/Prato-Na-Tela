package com.mycompany.pratonatela;

public class IngredienteReceita {
    private int id;
    private String nome;
    private String quantidade;
    private String observacoes;
    
    public IngredienteReceita(int id, String nome, String quantidade, String observacoes) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.observacoes = observacoes;
    }
    
    // Construtor para novo ingrediente (sem ID)
    public IngredienteReceita(String nome, String quantidade, String observacoes) {
        this(0, nome, quantidade, observacoes);
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getQuantidade() { return quantidade; }
    public String getObservacoes() { return observacoes; }
    public void setQuantidade(String quantidade) { this.quantidade = quantidade; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    
    @Override
    public String toString() {
        return nome + " - " + quantidade + (observacoes != null && !observacoes.isEmpty() ? " (" + observacoes + ")" : "");
    }
}