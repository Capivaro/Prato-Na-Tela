package com.mycompany.pratonatela;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

public class IngredienteScreen extends JFrame {
    private JTextField nomeField, descontoField, descricaoField, precoField, notaField;
    private JComboBox<String> gostoCombo;
    private boolean modoEdicao = false;
    private int idEdicao;
    private String nomeOriginal;
    
    // Construtor para CADASTRO
    public IngredienteScreen() {
        initializeUI();
        setTitle("Cadastro de Ingrediente");
        this.modoEdicao = false;
        carregarGostos();
    }
    
    // Construtor para EDICAO
    public IngredienteScreen(String nomeIngrediente) {
        initializeUI();
        setTitle("Editar Ingrediente");
        this.modoEdicao = true;
        this.nomeOriginal = nomeIngrediente;
        carregarGostos();
        carregarDados(nomeIngrediente);
    }
    
    private void initializeUI() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 550);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Titulo dinamico
        JLabel titulo = new JLabel(modoEdicao ? "Editar Ingrediente" : "Cadastro de Ingrediente");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Campos do formulario
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        
        // Criar campos
        nomeField = new JTextField();
        descontoField = new JTextField();
        descricaoField = new JTextField();
        precoField = new JTextField();
        notaField = new JTextField();
        gostoCombo = new JComboBox<>();
        
        formPanel.add(criarCampoComLabel("Nome:*", nomeField));
        formPanel.add(Box.createVerticalStrut(10));
        
        JPanel gostoPanel = new JPanel(new BorderLayout());
        JLabel gostoLabel = new JLabel("Gosto:*");
        gostoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gostoCombo.setFont(new Font("Arial", Font.PLAIN, 12));
        
        gostoPanel.add(gostoLabel, BorderLayout.NORTH);
        gostoPanel.add(gostoCombo, BorderLayout.CENTER);
        gostoPanel.setMaximumSize(new Dimension(350, 50));
        
        formPanel.add(gostoPanel);
        formPanel.add(Box.createVerticalStrut(10));
        
        formPanel.add(criarCampoComLabel("Desconto (%):", descontoField));
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(criarCampoComLabel("Descricao (opcional):", descricaoField));
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(criarCampoComLabel("Preco Medio (R$):*", precoField));
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(criarCampoComLabel("Nota (1-5, opcional):", notaField));
        
        // Botao Salvar/Atualizar
        JButton salvarBtn = new JButton(modoEdicao ? "Atualizar" : "Salvar");
        salvarBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        salvarBtn.setPreferredSize(new Dimension(120, 35));
        salvarBtn.setFont(new Font("Arial", Font.BOLD, 12));
        salvarBtn.setBackground(new Color(70, 130, 180));
        salvarBtn.setForeground(Color.WHITE);
        
        salvarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvarIngrediente();
            }
        });
        
        mainPanel.add(titulo);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(formPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(salvarBtn);
        
        add(mainPanel);
    }
    
    private JPanel criarCampoComLabel(String label, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel jLabel = new JLabel(label);
        jLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK));
        field.setFont(new Font("Arial", Font.PLAIN, 12));
        
        panel.add(jLabel, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        panel.setMaximumSize(new Dimension(350, 50));
        
        return panel;
    }
    
    private void carregarGostos() {
        try {
            gostoCombo.removeAllItems();
            gostoCombo.addItem("Selecione...");
            
            List<String> gostos = Data.getGostos();
            for (String gosto : gostos) {
                gostoCombo.addItem(gosto);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar gostos: " + e.getMessage());
        }
    }
    
    private void carregarDados(String nomeIngrediente) {
        try {
            Ingrediente ingrediente = Data.getIngredientePorNome(nomeIngrediente);
            if (ingrediente != null) {
                this.idEdicao = ingrediente.getId();
                nomeField.setText(ingrediente.getNome());
                
                if (ingrediente.getGosto() != null) {
                    gostoCombo.setSelectedItem(ingrediente.getGosto());
                }
                
                descontoField.setText(String.valueOf(ingrediente.getDesconto()));
                descricaoField.setText(ingrediente.getDescricao() != null ? ingrediente.getDescricao() : "");
                precoField.setText(String.valueOf(ingrediente.getPrecoMedio()));
                notaField.setText(ingrediente.getNota() > 0 ? String.valueOf(ingrediente.getNota()) : "");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados: " + e.getMessage());
        }
    }
    
    private void salvarIngrediente() {
        try {
            String nome = nomeField.getText().trim();
            String gosto = (String) gostoCombo.getSelectedItem();
            
            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome e obrigatorio!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if ("Selecione...".equals(gosto)) {
                JOptionPane.showMessageDialog(this, "Selecione um gosto!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Double desconto = 0.0;
            if (!descontoField.getText().trim().isEmpty()) {
                try {
                    desconto = Double.parseDouble(descontoField.getText().trim());
                    if (desconto < 0 || desconto > 100) {
                        JOptionPane.showMessageDialog(this, "Desconto deve ser entre 0 e 100%!", "Erro", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Desconto deve ser um numero valido!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            String descricao = descricaoField.getText().trim();
            
            Double precoMedio = 0.0;
            if (!precoField.getText().trim().isEmpty()) {
                try {
                    precoMedio = Double.parseDouble(precoField.getText().trim());
                    if (precoMedio < 0) {
                        JOptionPane.showMessageDialog(this, "Preco medio deve ser maior que zero!", "Erro", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Preco medio deve ser um numero valido!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } else {
                JOptionPane.showMessageDialog(this, "Preco medio e obrigatorio!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Double nota = null;
            if (!notaField.getText().trim().isEmpty()) {
                try {
                    nota = Double.parseDouble(notaField.getText().trim());
                    if (nota < 1 || nota > 5) {
                        JOptionPane.showMessageDialog(this, "Nota deve ser entre 1 e 5!", "Erro", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Nota deve ser um numero valido!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            if (modoEdicao) {
                Data.atualizarIngrediente(idEdicao, nome, gosto, desconto, descricao, precoMedio, nota);
                JOptionPane.showMessageDialog(this, "Ingrediente atualizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                Data.salvarIngrediente(nome, gosto, desconto, descricao, precoMedio, nota);
                JOptionPane.showMessageDialog(this, "Ingrediente salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
            
            dispose();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar ingrediente: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}