package com.mycompany.pratonatela;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class TipoScreen extends JFrame {
    private JTextField nomeField, notaField;
    private JTextArea descricaoArea;
    private boolean modoEdicao = false;
    private int idEdicao;
    private String nomeOriginal;
    
    // Construtor para CADASTRO
    public TipoScreen() {
        initializeUI();
        setTitle("Cadastro de Tipo");
        this.modoEdicao = false;
    }
    
    // Construtor para EDICAO
    public TipoScreen(String nomeTipo) {
        initializeUI();
        setTitle("Editar Tipo");
        this.modoEdicao = true;
        this.nomeOriginal = nomeTipo;
        carregarDados(nomeTipo);
    }
    
    private void initializeUI() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 500);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Titulo dinamico
        JLabel titulo = new JLabel(modoEdicao ? "EDITAR TIPO" : "CADASTRO TIPO");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Campos do formulario
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        
        // Criar campos
        nomeField = new JTextField();
        notaField = new JTextField();
        descricaoArea = new JTextArea(4, 30);
        
        formPanel.add(criarCampoComLabel("Nome do Tipo:*", nomeField));
        formPanel.add(Box.createVerticalStrut(20));
        
        // Area de descricao
        JPanel descPanel = new JPanel(new BorderLayout());
        JLabel descLabel = new JLabel("Descricao:");
        descLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        descricaoArea.setLineWrap(true);
        descricaoArea.setWrapStyleWord(true);
        descricaoArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        descricaoArea.setFont(new Font("Arial", Font.PLAIN, 12));
        
        descPanel.add(descLabel, BorderLayout.NORTH);
        descPanel.add(new JScrollPane(descricaoArea), BorderLayout.CENTER);
        descPanel.setMaximumSize(new Dimension(400, 120));
        
        formPanel.add(descPanel);
        formPanel.add(Box.createVerticalStrut(20));
        
        formPanel.add(criarCampoComLabel("Nota (1-5, opcional):", notaField));
        
        // Botao Salvar/Atualizar
        JButton salvarBtn = new JButton(modoEdicao ? "Atualizar Tipo" : "Salvar Tipo");
        salvarBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        salvarBtn.setPreferredSize(new Dimension(120, 35));
        salvarBtn.setFont(new Font("Arial", Font.BOLD, 14));
        salvarBtn.setBackground(new Color(70, 130, 180));
        salvarBtn.setForeground(Color.WHITE);
        
        salvarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvarTipo();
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
    
    private void carregarDados(String nomeTipo) {
        try {
            Tipo tipo = Data.getTipoPorNome(nomeTipo);
            if (tipo != null) {
                this.idEdicao = tipo.getId();
                nomeField.setText(tipo.getNome());
                descricaoArea.setText(tipo.getDescricao() != null ? tipo.getDescricao() : "");
                notaField.setText(tipo.getNota() > 0 ? String.valueOf(tipo.getNota()) : "");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados: " + e.getMessage());
        }
    }
    
    private void salvarTipo() {
        try {
            String nome = nomeField.getText().trim();
            String descricao = descricaoArea.getText().trim();
            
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
                Data.atualizarTipo(idEdicao, nome, descricao, nota);
                JOptionPane.showMessageDialog(this, "Tipo atualizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                Data.salvarTipo(nome, descricao, nota);
                JOptionPane.showMessageDialog(this, "Tipo salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
            
            dispose();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar tipo: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}