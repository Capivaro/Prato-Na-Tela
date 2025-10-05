package com.mycompany.pratonatela;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.List;

public class Screen extends JFrame {
    private List<Receita> receitas;
    private JPanel receitasPanel;
    private JLabel precoTotalLabel;
    private JComboBox<String> tipoComboFiltro, gostoComboFiltro, notaComboFiltro;
    private JTextField precoMaxField;
    private double precoTotal = 0.0;
    
    public Screen() {
        initializeUI();
        carregarReceitas();
    }
    
    private void initializeUI() {
        setTitle("Prato Na Tela");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 1000);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Titulo Principal
        JLabel titulo = new JLabel("Prato Na Tela");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Secao Filtros
        JPanel filtrosPanel = criarPanelFiltros();
        
        // Secao Preco Total
        JPanel precoPanel = criarPanelPrecoTotal();
        
        // Secao Receitas
        JPanel receitasContainer = criarPanelReceitas();
        
        // Secao Categorias
        JPanel categoriasPanel = criarCategoriasPanel();
        
        // Adiciona componentes ao painel principal
        mainPanel.add(titulo);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(filtrosPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(precoPanel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(receitasContainer);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(categoriasPanel);
        
        add(mainPanel);
    }
    
    private JPanel criarPanelFiltros() {
        JPanel filtrosPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filtrosPanel.setBorder(BorderFactory.createTitledBorder("Filtros"));
        filtrosPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Tipo
        JLabel tipoLabel = new JLabel("Tipo:");
        tipoComboFiltro = new JComboBox<>();
        tipoComboFiltro.addItem("Todos");
        
        // Gosto
        JLabel gostoLabel = new JLabel("Gosto:");
        gostoComboFiltro = new JComboBox<>();
        gostoComboFiltro.addItem("Todos");
        
        // Nota
        JLabel notaLabel = new JLabel("Nota minima:");
        notaComboFiltro = new JComboBox<>(new String[]{"Todas", "1", "2", "3", "4", "5"});
        
        // Preco maximo
        JLabel precoLabel = new JLabel("Preco maximo R$:");
        precoMaxField = new JTextField(8);
        
        // Botao Filtrar
        JButton filtrarBtn = new JButton("Filtrar");
        filtrarBtn.addActionListener(e -> aplicarFiltros());
        
        // Botao Limpar Filtros
        JButton limparBtn = new JButton("Limpar");
        limparBtn.addActionListener(e -> limparFiltros());
        
        // Carregar combos
        carregarCombosFiltro();
        
        filtrosPanel.add(tipoLabel);
        filtrosPanel.add(tipoComboFiltro);
        filtrosPanel.add(Box.createHorizontalStrut(10));
        filtrosPanel.add(gostoLabel);
        filtrosPanel.add(gostoComboFiltro);
        filtrosPanel.add(Box.createHorizontalStrut(10));
        filtrosPanel.add(notaLabel);
        filtrosPanel.add(notaComboFiltro);
        filtrosPanel.add(Box.createHorizontalStrut(10));
        filtrosPanel.add(precoLabel);
        filtrosPanel.add(precoMaxField);
        filtrosPanel.add(Box.createHorizontalStrut(10));
        filtrosPanel.add(filtrarBtn);
        filtrosPanel.add(limparBtn);
        
        return filtrosPanel;
    }
    
    private JPanel criarPanelPrecoTotal() {
        JPanel precoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        precoPanel.setBorder(BorderFactory.createTitledBorder("Preco Total Selecionado"));
        precoTotalLabel = new JLabel("R$ 0,00");
        precoTotalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        precoTotalLabel.setForeground(Color.BLUE);
        precoPanel.add(precoTotalLabel);
        precoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        return precoPanel;
    }
    
    private JPanel criarPanelReceitas() {
        JPanel receitasContainer = new JPanel();
        receitasContainer.setLayout(new BoxLayout(receitasContainer, BoxLayout.Y_AXIS));
        receitasContainer.setBorder(BorderFactory.createTitledBorder("Receitas Disponiveis"));
        
        receitasPanel = new JPanel();
        receitasPanel.setLayout(new BoxLayout(receitasPanel, BoxLayout.Y_AXIS));
        
        JScrollPane scrollPane = new JScrollPane(receitasPanel);
        scrollPane.setPreferredSize(new Dimension(850, 500));
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        receitasContainer.add(scrollPane);
        return receitasContainer;
    }
    
    private JPanel criarCategoriasPanel() {
        JPanel categoriasPanel = new JPanel();
        categoriasPanel.setLayout(new BoxLayout(categoriasPanel, BoxLayout.Y_AXIS));
        categoriasPanel.setBorder(BorderFactory.createTitledBorder("Gerenciamento"));
        
        // Subsecao Cadastro
        JPanel cadastroPanel = new JPanel();
        cadastroPanel.setLayout(new BoxLayout(cadastroPanel, BoxLayout.Y_AXIS));
        cadastroPanel.setBorder(BorderFactory.createTitledBorder("Cadastro"));
        cadastroPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel botoesCadastroPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botoesCadastroPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton receitaBtn = createMenuButton("Receita");
        JButton ingredienteBtn = createMenuButton("Ingrediente");
        JButton gostoBtn = createMenuButton("Gosto");
        JButton tipoBtn = createMenuButton("Tipo");
        
        botoesCadastroPanel.add(receitaBtn);
        botoesCadastroPanel.add(ingredienteBtn);
        botoesCadastroPanel.add(gostoBtn);
        botoesCadastroPanel.add(tipoBtn);
        
        cadastroPanel.add(Box.createVerticalStrut(8));
        cadastroPanel.add(botoesCadastroPanel);
        
        // Subsecao Editar
        JPanel editarPanel = new JPanel();
        editarPanel.setLayout(new BoxLayout(editarPanel, BoxLayout.Y_AXIS));
        editarPanel.setBorder(BorderFactory.createTitledBorder("Editar/Excluir"));
        editarPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel botoesEditarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botoesEditarPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton editarBtn = createMenuButton("Editar/Excluir");
        JButton atualizarBtn = createMenuButton("Atualizar Lista");
        
        botoesEditarPanel.add(editarBtn);
        botoesEditarPanel.add(atualizarBtn);

        editarPanel.add(Box.createVerticalStrut(8));
        editarPanel.add(botoesEditarPanel);
        
        // Acoes dos botoes
        receitaBtn.addActionListener(e -> new ReceitaScreen().setVisible(true));
        ingredienteBtn.addActionListener(e -> new IngredienteScreen().setVisible(true));
        gostoBtn.addActionListener(e -> new GostoScreen().setVisible(true));
        tipoBtn.addActionListener(e -> new TipoScreen().setVisible(true));
        editarBtn.addActionListener(e -> new EditarScreen().setVisible(true));
        atualizarBtn.addActionListener(e -> {
            carregarReceitas();
            JOptionPane.showMessageDialog(this, "Lista de receitas atualizada!");
        });
        
        categoriasPanel.add(cadastroPanel);
        categoriasPanel.add(Box.createVerticalStrut(15));
        categoriasPanel.add(editarPanel);
        
        return categoriasPanel;
    }
    
    private void carregarCombosFiltro() {
        try {
            // Carregar tipos
            tipoComboFiltro.removeAllItems();
            tipoComboFiltro.addItem("Todos");
            List<String> tipos = Data.getTipos();
            for (String tipo : tipos) {
                tipoComboFiltro.addItem(tipo);
            }
            
            // Carregar gostos
            gostoComboFiltro.removeAllItems();
            gostoComboFiltro.addItem("Todos");
            List<String> gostos = Data.getGostos();
            for (String gosto : gostos) {
                gostoComboFiltro.addItem(gosto);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar filtros: " + e.getMessage());
        }
    }
    
    private void carregarReceitas() {
        try {
            receitas = Data.getReceitas(null, null, null, null);
            atualizarListaReceitas();
            carregarCombosFiltro(); 
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar receitas: " + e.getMessage());
        }
    }
    
    private void aplicarFiltros() {
        try {
            String tipoFiltro = tipoComboFiltro.getSelectedItem().equals("Todos") ? null : (String) tipoComboFiltro.getSelectedItem();
            String gostoFiltro = gostoComboFiltro.getSelectedItem().equals("Todos") ? null : (String) gostoComboFiltro.getSelectedItem();
            Double notaFiltro = notaComboFiltro.getSelectedItem().equals("Todas") ? null : Double.parseDouble((String) notaComboFiltro.getSelectedItem());
            Double precoFiltro = null;
            
            try {
                if (!precoMaxField.getText().isEmpty()) {
                    precoFiltro = Double.parseDouble(precoMaxField.getText());
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Preco deve ser um numero valido!");
                return;
            }
            
            receitas = Data.getReceitas(tipoFiltro, gostoFiltro, notaFiltro, precoFiltro);
            atualizarListaReceitas();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao filtrar receitas: " + e.getMessage());
        }
    }
    
    private void limparFiltros() {
        tipoComboFiltro.setSelectedItem("Todos");
        gostoComboFiltro.setSelectedItem("Todos");
        notaComboFiltro.setSelectedItem("Todas");
        precoMaxField.setText("");
        carregarReceitas();
    }
    
    private void atualizarListaReceitas() {
        receitasPanel.removeAll();
        precoTotal = 0.0;
        precoTotalLabel.setText("R$ 0,00");
        
        if (receitas.isEmpty()) {
            JPanel emptyPanel = new JPanel();
            emptyPanel.add(new JLabel("Nenhuma receita encontrada"));
            receitasPanel.add(emptyPanel);
        } else {
            for (Receita receita : receitas) {
                JPanel receitaPanel = createReceitaPanel(receita);
                receitasPanel.add(receitaPanel);
                receitasPanel.add(Box.createVerticalStrut(10));
            }
        }
        
        receitasPanel.revalidate();
        receitasPanel.repaint();
    }
    
    private JPanel createReceitaPanel(Receita receita) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(receita.isSelecionada() ? Color.BLUE : Color.GRAY, 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        panel.setBackground(receita.isSelecionada() ? new Color(220, 240, 255) : new Color(250, 250, 250));
        panel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // Checkbox para selecao
        JCheckBox selecionarCheck = new JCheckBox(receita.getNome());
        selecionarCheck.setSelected(receita.isSelecionada());
        selecionarCheck.setFont(new Font("Arial", Font.BOLD, 16));
        
        // Informacoes da receita
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(0, 2, 10, 5));
        infoPanel.setBackground(panel.getBackground());
        
        JLabel tipoLabel = new JLabel("Tipo: " + (receita.getTipo() != null ? receita.getTipo() : "N/A"));
        JLabel gostoLabel = new JLabel("Gosto: " + (receita.getGosto() != null ? receita.getGosto() : "N/A"));
        JLabel precoLabel = new JLabel("Preco: R$ " + String.format("%.2f", receita.getPrecoMedio()));
        JLabel notaLabel = new JLabel("Nota: " + (receita.getNota() > 0 ? "* ".repeat((int)receita.getNota()) + String.format(" (%.1f)", receita.getNota()) : "N/A"));
        
        tipoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gostoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        precoLabel.setFont(new Font("Arial", Font.BOLD, 12));
        notaLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        notaLabel.setForeground(Color.ORANGE);
        
        infoPanel.add(tipoLabel);
        infoPanel.add(gostoLabel);
        infoPanel.add(precoLabel);
        infoPanel.add(notaLabel);
        
        // Descricao
        JLabel descLabel = new JLabel("<html><body style='width: 800px'>" + 
            (receita.getDescricao() != null && !receita.getDescricao().isEmpty() ? 
             receita.getDescricao() : "Sem descricao") + "</body></html>");
        descLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        descLabel.setForeground(Color.DARK_GRAY);
        
        JPanel ingredientesPanel = new JPanel();
        ingredientesPanel.setLayout(new BoxLayout(ingredientesPanel, BoxLayout.Y_AXIS));
        ingredientesPanel.setBackground(panel.getBackground());
        ingredientesPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        if (!receita.getIngredientes().isEmpty()) {
            JLabel ingredientesLabel = new JLabel("Ingredientes:");
            ingredientesLabel.setFont(new Font("Arial", Font.BOLD, 12));
            ingredientesLabel.setForeground(new Color(0, 100, 0));
            ingredientesPanel.add(ingredientesLabel);
            
            for (IngredienteReceita ingrediente : receita.getIngredientes()) {
                JLabel ingredienteLabel = new JLabel("• " + ingrediente.getNome() + 
                    " - " + ingrediente.getQuantidade() +
                    (ingrediente.getObservacoes() != null && !ingrediente.getObservacoes().isEmpty() ? 
                     " (" + ingrediente.getObservacoes() + ")" : ""));
                ingredienteLabel.setFont(new Font("Arial", Font.PLAIN, 11));
                ingredienteLabel.setForeground(Color.DARK_GRAY);
                ingredientesPanel.add(ingredienteLabel);
            }
        } else {
            JLabel semIngredientesLabel = new JLabel("Sem ingredientes cadastrados");
            semIngredientesLabel.setFont(new Font("Arial", Font.ITALIC, 11));
            semIngredientesLabel.setForeground(Color.GRAY);
            ingredientesPanel.add(semIngredientesLabel);
        }
        
        selecionarCheck.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        ingredientesPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Acao do checkbox
        selecionarCheck.addActionListener(e -> {
            receita.setSelecionada(selecionarCheck.isSelected());
            panel.setBackground(receita.isSelecionada() ? new Color(220, 240, 255) : new Color(250, 250, 250));
            panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(receita.isSelecionada() ? Color.BLUE : Color.GRAY, 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
            atualizarPrecoTotal();
        });
        
        panel.add(selecionarCheck);
        panel.add(Box.createVerticalStrut(8));
        panel.add(infoPanel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(descLabel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(ingredientesPanel);
        
        return panel;
    }
    
    private void atualizarPrecoTotal() {
        precoTotal = 0.0;
        for (Receita receita : receitas) {
            if (receita.isSelecionada()) {
                precoTotal += receita.getPrecoMedio();
            }
        }
        precoTotalLabel.setText(String.format("R$ %.2f", precoTotal));
        
        // Mudar cor baseada no valor
        if (precoTotal > 0) {
            precoTotalLabel.setForeground(Color.RED);
        } else {
            precoTotalLabel.setForeground(Color.BLUE);
        }
    }
    
    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(120, 35));
        button.setFont(new Font("Arial", Font.PLAIN, 12));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(100, 149, 237));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(70, 130, 180));
            }
        });
        
        return button;
    }
}