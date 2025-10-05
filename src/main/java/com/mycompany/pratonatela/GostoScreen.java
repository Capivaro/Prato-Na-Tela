package com.mycompany.pratonatela;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class GostoScreen extends JFrame {
    private JTextField nomeField, especificacoesField, notaField;
    private boolean modoEdicao = false;
    private int idEdicao;
    private String nomeOriginal;
    
    // Construtor para CADASTRO
    public GostoScreen() {
        initializeUI();
        setTitle("Cadastro de Gosto");
        this.modoEdicao = false;
    }
    
    // Construtor para EDICAO
    public GostoScreen(String nomeGosto) {
        initializeUI();
        setTitle("Editar Gosto");
        this.modoEdicao = true;
        this.nomeOriginal = nomeGosto;
        carregarDados(nomeGosto);
    }
    
    private void initializeUI() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 350);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Titulo dinamico
        JLabel titulo = new JLabel(modoEdicao ? "Editar Gosto" : "Cadastro de Gosto");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Campos do formulario
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        
        // Criar campos
        nomeField = new JTextField();
        especificacoesField = new JTextField();
        notaField = new JTextField();
        
        formPanel.add(criarCampoComLabel("Nome:*", nomeField));
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(criarCampoComLabel("Especificacoes (opcional):", especificacoesField));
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
                salvarGosto();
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
    
    private void carregarDados(String nomeGosto) {
        try {
            Gosto gosto = Data.getGostoPorNome(nomeGosto);
            if (gosto != null) {
                this.idEdicao = gosto.getId();
                nomeField.setText(gosto.getNome());
                especificacoesField.setText(gosto.getEspecificacoes() != null ? gosto.getEspecificacoes() : "");
                notaField.setText(gosto.getNota() > 0 ? String.valueOf(gosto.getNota()) : "");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados: " + e.getMessage());
        }
    }
    
    private void salvarGosto() {
        try {
            String nome = nomeField.getText().trim();
            String especificacoes = especificacoesField.getText().trim();
            
            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome e obrigatorio!", "Erro", JOptionPane.ERROR_MESSAGE);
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
                Data.atualizarGosto(idEdicao, nome, especificacoes, nota);
                JOptionPane.showMessageDialog(this, "Gosto atualizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                Data.salvarGosto(nome, especificacoes, nota);
                JOptionPane.showMessageDialog(this, "Gosto salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
            
            dispose();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar gosto: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}