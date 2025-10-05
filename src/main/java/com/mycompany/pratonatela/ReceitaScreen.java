package com.mycompany.pratonatela;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReceitaScreen extends JFrame {
    private JTextField nomeField, descricaoField, precoField, notaField;
    private JComboBox<String> tipoCombo, gostoCombo, ingredienteCombo;
    private JTextField quantidadeField, observacoesField;
    private JList<IngredienteReceita> ingredientesList;
    private DefaultListModel<IngredienteReceita> ingredientesListModel;
    private JButton adicionarIngredienteBtn, removerIngredienteBtn;
    private boolean modoEdicao = false;
    private int idEdicao;
    private String nomeOriginal;
    
    // Construtor para cadastro
    public ReceitaScreen() {
        initializeUI();
        setTitle("Cadastro de Receita");
        this.modoEdicao = false;
        carregarCombos();
    }
    
    // Construtor para edicao
    public ReceitaScreen(String nomeReceita) {
        initializeUI();
        setTitle("Editar Receita");
        this.modoEdicao = true;
        this.nomeOriginal = nomeReceita;
        carregarCombos();
        carregarDados(nomeReceita);
    }
    
    private void initializeUI() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 700);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Titulo
        JLabel titulo = new JLabel(modoEdicao ? "Editar Receita" : "Cadastro de Receita");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Campos do formulario
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        
        // Criar campos basicos
        nomeField = new JTextField();
        descricaoField = new JTextField();
        precoField = new JTextField();
        notaField = new JTextField();
        tipoCombo = new JComboBox<>();
        gostoCombo = new JComboBox<>();
        
        formPanel.add(criarCampoComLabel("Nome:*", nomeField));
        formPanel.add(Box.createVerticalStrut(10));
        
        JPanel tipoPanel = new JPanel(new BorderLayout());
        JLabel tipoLabel = new JLabel("Tipo:*");
        tipoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        tipoCombo.setFont(new Font("Arial", Font.PLAIN, 12));
        tipoPanel.add(tipoLabel, BorderLayout.NORTH);
        tipoPanel.add(tipoCombo, BorderLayout.CENTER);
        tipoPanel.setMaximumSize(new Dimension(400, 50));
        formPanel.add(tipoPanel);
        formPanel.add(Box.createVerticalStrut(10));
        
        JPanel gostoPanel = new JPanel(new BorderLayout());
        JLabel gostoLabel = new JLabel("Gosto:*");
        gostoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gostoCombo.setFont(new Font("Arial", Font.PLAIN, 12));
        gostoPanel.add(gostoLabel, BorderLayout.NORTH);
        gostoPanel.add(gostoCombo, BorderLayout.CENTER);
        gostoPanel.setMaximumSize(new Dimension(400, 50));
        formPanel.add(gostoPanel);
        formPanel.add(Box.createVerticalStrut(10));
        
        formPanel.add(criarCampoComLabel("Descricao (opcional):", descricaoField));
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(criarCampoComLabel("Preco Medio (R$):*", precoField));
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(criarCampoComLabel("Nota (1-5, opcional):", notaField));
        formPanel.add(Box.createVerticalStrut(20));
        
        JLabel ingredientesLabel = new JLabel("Ingredientes:");
        ingredientesLabel.setFont(new Font("Arial", Font.BOLD, 14));
        ingredientesLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(ingredientesLabel);
        formPanel.add(Box.createVerticalStrut(10));
        
        // Painel para adicionar ingredientes
        JPanel addIngredientePanel = new JPanel();
        addIngredientePanel.setLayout(new BoxLayout(addIngredientePanel, BoxLayout.Y_AXIS));
        addIngredientePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Combo ingredientes
        JPanel ingredienteComboPanel = new JPanel(new BorderLayout());
        JLabel ingredienteLabel = new JLabel("Ingrediente:");
        ingredienteLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        ingredienteCombo = new JComboBox<>();
        ingredienteCombo.setFont(new Font("Arial", Font.PLAIN, 12));
        ingredienteComboPanel.add(ingredienteLabel, BorderLayout.NORTH);
        ingredienteComboPanel.add(ingredienteCombo, BorderLayout.CENTER);
        ingredienteComboPanel.setMaximumSize(new Dimension(400, 50));
        
        // Campos quantidade e observacoes
        JPanel detalhesPanel = new JPanel();
        detalhesPanel.setLayout(new GridLayout(1, 2, 10, 0));
        
        quantidadeField = new JTextField();
        observacoesField = new JTextField();
        
        detalhesPanel.add(criarCampoComLabelPequeno("Quantidade:", quantidadeField));
        detalhesPanel.add(criarCampoComLabelPequeno("Observacoes:", observacoesField));
        detalhesPanel.setMaximumSize(new Dimension(400, 50));
        
        // Botoes para ingredientes
        JPanel botoesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        adicionarIngredienteBtn = new JButton("Adicionar Ingrediente");
        removerIngredienteBtn = new JButton("Remover Selecionado");
        
        adicionarIngredienteBtn.setFont(new Font("Arial", Font.PLAIN, 12));
        removerIngredienteBtn.setFont(new Font("Arial", Font.PLAIN, 12));
        
        adicionarIngredienteBtn.addActionListener(e -> adicionarIngrediente());
        removerIngredienteBtn.addActionListener(e -> removerIngrediente());
        
        botoesPanel.add(adicionarIngredienteBtn);
        botoesPanel.add(removerIngredienteBtn);
        botoesPanel.setMaximumSize(new Dimension(400, 40));
        
        addIngredientePanel.add(ingredienteComboPanel);
        addIngredientePanel.add(Box.createVerticalStrut(5));
        addIngredientePanel.add(detalhesPanel);
        addIngredientePanel.add(Box.createVerticalStrut(5));
        addIngredientePanel.add(botoesPanel);
        
        formPanel.add(addIngredientePanel);
        formPanel.add(Box.createVerticalStrut(10));
        
        // Lista de ingredientes adicionados
        ingredientesListModel = new DefaultListModel<>();
        ingredientesList = new JList<>(ingredientesListModel);
        ingredientesList.setFont(new Font("Arial", Font.PLAIN, 12));
        JScrollPane listaScroll = new JScrollPane(ingredientesList);
        listaScroll.setPreferredSize(new Dimension(400, 120));
        listaScroll.setMaximumSize(new Dimension(400, 120));
        formPanel.add(listaScroll);
        
        // Botao Salvar/Atualizar
        JButton salvarBtn = new JButton(modoEdicao ? "Atualizar Receita" : "Salvar Receita");
        salvarBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        salvarBtn.setPreferredSize(new Dimension(150, 35));
        salvarBtn.setFont(new Font("Arial", Font.BOLD, 12));
        salvarBtn.setBackground(new Color(70, 130, 180));
        salvarBtn.setForeground(Color.WHITE);
        
        salvarBtn.addActionListener(e -> salvarReceita());
        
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
        panel.setMaximumSize(new Dimension(400, 50));
        return panel;
    }
    
    private JPanel criarCampoComLabelPequeno(String label, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel jLabel = new JLabel(label);
        jLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        field.setFont(new Font("Arial", Font.PLAIN, 12));
        panel.add(jLabel, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }
    
    private void carregarCombos() {
        try {
            // Carregar tipos
            tipoCombo.removeAllItems();
            tipoCombo.addItem("Selecione...");
            List<String> tipos = Data.getTipos();
            for (String tipo : tipos) {
                tipoCombo.addItem(tipo);
            }
            
            // Carregar gostos
            gostoCombo.removeAllItems();
            gostoCombo.addItem("Selecione...");
            List<String> gostos = Data.getGostos();
            for (String gosto : gostos) {
                gostoCombo.addItem(gosto);
            }
            
            // Carregar ingredientes
            ingredienteCombo.removeAllItems();
            ingredienteCombo.addItem("Selecione...");
            List<String> ingredientes = Data.getIngredientes();
            for (String ingrediente : ingredientes) {
                ingredienteCombo.addItem(ingrediente);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados: " + e.getMessage());
        }
    }
    
    private void carregarDados(String nomeReceita) {
        try {
            Receita receita = Data.getReceitaPorNome(nomeReceita);
            if (receita != null) {
                this.idEdicao = receita.getId();
                nomeField.setText(receita.getNome());
                
                if (receita.getTipo() != null) {
                    tipoCombo.setSelectedItem(receita.getTipo());
                }
                
                if (receita.getGosto() != null) {
                    gostoCombo.setSelectedItem(receita.getGosto());
                }
                
                descricaoField.setText(receita.getDescricao() != null ? receita.getDescricao() : "");
                precoField.setText(String.valueOf(receita.getPrecoMedio()));
                notaField.setText(receita.getNota() > 0 ? String.valueOf(receita.getNota()) : "");
                
                // Carregar ingredientes da receita
                List<IngredienteReceita> ingredientes = Data.getIngredientesReceita(this.idEdicao);
                for (IngredienteReceita ingrediente : ingredientes) {
                    ingredientesListModel.addElement(ingrediente);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados: " + e.getMessage());
        }
    }
    
    private void adicionarIngrediente() {
        String ingredienteSelecionado = (String) ingredienteCombo.getSelectedItem();
        String quantidade = quantidadeField.getText().trim();
        
        if ("Selecione...".equals(ingredienteSelecionado)) {
            JOptionPane.showMessageDialog(this, "Selecione um ingrediente!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (quantidade.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe a quantidade!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String observacoes = observacoesField.getText().trim();
        IngredienteReceita novoIngrediente = new IngredienteReceita(ingredienteSelecionado, quantidade, observacoes);
        ingredientesListModel.addElement(novoIngrediente);
        
        // Limpar campos
        quantidadeField.setText("");
        observacoesField.setText("");
        ingredienteCombo.setSelectedIndex(0);
    }
    
    private void removerIngrediente() {
        int selectedIndex = ingredientesList.getSelectedIndex();
        if (selectedIndex != -1) {
            ingredientesListModel.remove(selectedIndex);
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um ingrediente para remover!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void salvarReceita() {
        try {
            // Validacoes basicas (mantenha as que voce ja tinha)
            String nome = nomeField.getText().trim();
            String tipo = (String) tipoCombo.getSelectedItem();
            String gosto = (String) gostoCombo.getSelectedItem();
            String descricao = descricaoField.getText().trim();
            
            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome e obrigatorio!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if ("Selecione...".equals(tipo)) {
                JOptionPane.showMessageDialog(this, "Selecione um tipo!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if ("Selecione...".equals(gosto)) {
                JOptionPane.showMessageDialog(this, "Selecione um gosto!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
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
            
            // Salvar/Atualizar receita
            if (modoEdicao) {
                Data.atualizarReceita(idEdicao, nome, tipo, gosto, descricao, precoMedio, nota);
                
                // Atualizar ingredientes
                Data.limparIngredientesReceita(idEdicao);
                for (int i = 0; i < ingredientesListModel.size(); i++) {
                    IngredienteReceita ingrediente = ingredientesListModel.getElementAt(i);
                    Data.adicionarIngredienteReceita(idEdicao, ingrediente.getNome(), ingrediente.getQuantidade(), ingrediente.getObservacoes());
                }
                
                JOptionPane.showMessageDialog(this, "Receita atualizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                Data.salvarReceita(nome, tipo, gosto, descricao, precoMedio, nota);
                
                // Buscar ID da receita recem-criada para adicionar ingredientes
                Receita receitaCriada = Data.getReceitaPorNome(nome);
                if (receitaCriada != null) {
                    for (int i = 0; i < ingredientesListModel.size(); i++) {
                        IngredienteReceita ingrediente = ingredientesListModel.getElementAt(i);
                        Data.adicionarIngredienteReceita(receitaCriada.getId(), ingrediente.getNome(), ingrediente.getQuantidade(), ingrediente.getObservacoes());
                    }
                }
                
                JOptionPane.showMessageDialog(this, "Receita salva com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
            
            dispose();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar receita: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}