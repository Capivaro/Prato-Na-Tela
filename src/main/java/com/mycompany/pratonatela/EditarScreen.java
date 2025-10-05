package com.mycompany.pratonatela;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.List;

public class EditarScreen extends JFrame {
    private JComboBox<String> categoriaCombo;
    private JComboBox<String> itemCombo;
    
    public EditarScreen() {
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Editar/Excluir");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Titulo
        JLabel titulo = new JLabel("Editar/Excluir");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Secao Categoria
        JPanel categoriaPanel = new JPanel();
        categoriaPanel.setLayout(new BoxLayout(categoriaPanel, BoxLayout.Y_AXIS));
        categoriaPanel.setBorder(BorderFactory.createTitledBorder("Categoria"));
        
        // Linha Categoria
        JPanel categoriaRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel categoriaLabel = new JLabel("Categoria:");
        categoriaLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
        categoriaCombo = new JComboBox<>(new String[]{
            "Selecione...", "Receita", "Ingrediente", "Gosto", "Tipo"
        });
        categoriaCombo.setPreferredSize(new Dimension(150, 25));
        
        categoriaRow.add(categoriaLabel);
        categoriaRow.add(Box.createHorizontalStrut(10));
        categoriaRow.add(categoriaCombo);
        categoriaRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Linha Item
        JPanel itemRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel itemLabel = new JLabel("Item:");
        itemLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
        itemCombo = new JComboBox<>(new String[]{
            "Selecione primeiro a categoria..."
        });
        itemCombo.setPreferredSize(new Dimension(200, 25));
        
        itemRow.add(itemLabel);
        itemRow.add(Box.createHorizontalStrut(38));
        itemRow.add(itemCombo);
        itemRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        categoriaPanel.add(Box.createVerticalStrut(10));
        categoriaPanel.add(categoriaRow);
        categoriaPanel.add(Box.createVerticalStrut(10));
        categoriaPanel.add(itemRow);
        categoriaPanel.add(Box.createVerticalStrut(10));
        
        // Botao Atualizar Lista
        JButton atualizarBtn = new JButton("Atualizar Lista");
        atualizarBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        atualizarBtn.setPreferredSize(new Dimension(140, 30));
        atualizarBtn.setFont(new Font("Arial", Font.PLAIN, 11));
        atualizarBtn.setBackground(new Color(100, 149, 237));
        atualizarBtn.setForeground(Color.WHITE);
        
        atualizarBtn.addActionListener(e -> {
            String categoriaSelecionada = (String) categoriaCombo.getSelectedItem();
            if (!"Selecione...".equals(categoriaSelecionada)) {
                atualizarItensCombo(categoriaSelecionada);
                JOptionPane.showMessageDialog(this, "Lista atualizada!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        JPanel atualizarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        atualizarPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        atualizarPanel.add(atualizarBtn);
        
        // Botoes de Acao
        JPanel botoesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botoesPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Botao Editar
        JButton editarBtn = new JButton("Editar");
        editarBtn.setPreferredSize(new Dimension(120, 35));
        editarBtn.setFont(new Font("Arial", Font.BOLD, 12));
        editarBtn.setBackground(new Color(70, 130, 180));
        editarBtn.setForeground(Color.WHITE);
        
        // Botao Excluir
        JButton excluirBtn = new JButton("Excluir");
        excluirBtn.setPreferredSize(new Dimension(120, 35));
        excluirBtn.setFont(new Font("Arial", Font.BOLD, 12));
        excluirBtn.setBackground(new Color(220, 80, 80));
        excluirBtn.setForeground(Color.WHITE);
        
        botoesPanel.add(editarBtn);
        botoesPanel.add(Box.createHorizontalStrut(10));
        botoesPanel.add(excluirBtn);
        
        // Acao do combo box de categoria
        categoriaCombo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String categoriaSelecionada = (String) categoriaCombo.getSelectedItem();
                if (!"Selecione...".equals(categoriaSelecionada)) {
                    atualizarItensCombo(categoriaSelecionada);
                } else {
                    itemCombo.removeAllItems();
                    itemCombo.addItem("Selecione primeiro a categoria...");
                }
            }
        });
        
        // Acao do botao editar
        editarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String categoria = (String) categoriaCombo.getSelectedItem();
                String item = (String) itemCombo.getSelectedItem();
                
                if (validarSelecao(categoria, item)) {
                    abrirTelaEdicao(categoria, item);
                }
            }
        });
        
        // Acao do botao excluir
        excluirBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String categoria = (String) categoriaCombo.getSelectedItem();
                String item = (String) itemCombo.getSelectedItem();
                
                if (validarSelecao(categoria, item)) {
                    excluirItem(categoria, item);
                }
            }
        });
        
        // Adiciona componentes ao painel principal
        mainPanel.add(titulo);
        mainPanel.add(Box.createVerticalStrut(25));
        mainPanel.add(categoriaPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(atualizarPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(botoesPanel);
        mainPanel.add(Box.createVerticalStrut(25));
        
        add(mainPanel);
    }
    
    private boolean validarSelecao(String categoria, String item) {
        if ("Selecione...".equals(categoria)) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecione uma categoria.", 
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        if (item == null || item.isEmpty() || 
            "Selecione primeiro a categoria...".equals(item) || 
            "Nenhum item encontrado".equals(item) ||
            "Erro ao carregar".equals(item)) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecione um item valido para " + categoria.toLowerCase() + ".", 
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    private void atualizarItensCombo(String categoria) {
        itemCombo.removeAllItems();
        
        try {
            List<String> itens = null;
            
            switch (categoria) {
                case "Receita":
                    itens = Data.getReceitasNomes();
                    break;
                case "Ingrediente":
                    itens = Data.getIngredientes();
                    break;
                case "Gosto":
                    itens = Data.getGostos();
                    break;
                case "Tipo":
                    itens = Data.getTipos();
                    break;
                default:
                    itemCombo.addItem("Selecione primeiro a categoria...");
                    return;
            }
            
            if (itens != null && !itens.isEmpty()) {
                for (String item : itens) {
                    itemCombo.addItem(item);
                }
            } else {
                itemCombo.addItem("Nenhum item encontrado");
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar itens: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            itemCombo.addItem("Erro ao carregar");
        }
    }
    
    private void abrirTelaEdicao(String categoria, String item) {
        try {
            boolean itemExiste = false;
            
            switch (categoria) {
                case "Receita":
                    Receita receita = Data.getReceitaPorNome(item);
                    if (receita != null) {
                        new ReceitaScreen(item).setVisible(true);
                        itemExiste = true;
                    }
                    break;
                    
                case "Ingrediente":
                    Ingrediente ingrediente = Data.getIngredientePorNome(item);
                    if (ingrediente != null) {
                        new IngredienteScreen(item).setVisible(true);
                        itemExiste = true;
                    }
                    break;
                    
                case "Gosto":
                    Gosto gosto = Data.getGostoPorNome(item);
                    if (gosto != null) {
                        new GostoScreen(item).setVisible(true);
                        itemExiste = true;
                    }
                    break;
                    
                case "Tipo":
                    Tipo tipo = Data.getTipoPorNome(item);
                    if (tipo != null) {
                        new TipoScreen(item).setVisible(true);
                        itemExiste = true;
                    }
                    break;
            }
            
            if (itemExiste) {
                // Fecha a tela de selecao apos abrir a tela de edicao
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, 
                    categoria + " nao encontrado(a)!", 
                    "Erro", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao abrir edicao: " + e.getMessage(), 
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void excluirItem(String categoria, String item) {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "<html><b>Tem certeza que deseja excluir?</b><br><br>" +
            "Categoria: " + categoria + "<br>" +
            "Item: " + item + "</html>",
            "Confirmar Exclusao",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                boolean sucesso = false;
                String mensagemSucesso = "";
                
                switch (categoria) {
                    case "Receita":
                        sucesso = Data.excluirReceita(item);
                        mensagemSucesso = "Receita excluida com sucesso!";
                        break;
                        
                    case "Ingrediente":
                        // Verificar se o ingrediente esta em alguma receita
                        if (isIngredienteEmUso(item)) {
                            JOptionPane.showMessageDialog(this, 
                                "Nao e possivel excluir este ingrediente pois esta sendo usado em receitas!", 
                                "Erro", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        sucesso = Data.excluirIngrediente(item);
                        mensagemSucesso = "Ingrediente excluido com sucesso!";
                        break;
                        
                    case "Gosto":
                        // Verificar se o gosto esta sendo usado
                        if (Data.isGostoEmUso(item)) {
                            JOptionPane.showMessageDialog(this, 
                                "Nao e possivel excluir este gosto pois esta sendo usado por ingredientes!", 
                                "Erro", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        sucesso = Data.excluirGosto(item);
                        mensagemSucesso = "Gosto excluido com sucesso!";
                        break;
                        
                    case "Tipo":
                        // Verificar se o tipo esta sendo usado
                        if (Data.isTipoEmUso(item)) {
                            JOptionPane.showMessageDialog(this, 
                                "Nao e possivel excluir este tipo pois esta sendo usado por receitas!", 
                                "Erro", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        sucesso = Data.excluirTipo(item);
                        mensagemSucesso = "Tipo excluido com sucesso!";
                        break;
                }
                
                if (sucesso) {
                    JOptionPane.showMessageDialog(this, mensagemSucesso, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    // Atualizar a lista de itens
                    atualizarItensCombo(categoria);
                } else {
                    JOptionPane.showMessageDialog(this, 
                        categoria + " nao encontrado(a)!", 
                        "Erro", JOptionPane.ERROR_MESSAGE);
                }
                
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, 
                    "Erro ao excluir item: " + e.getMessage(), 
                    "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private boolean isIngredienteEmUso(String nomeIngrediente) throws SQLException {
        // Verificar se o ingrediente esta sendo usado em alguma receita
        String sql = "SELECT COUNT(*) FROM receita_ingredientes ri " +
                    "JOIN ingredientes i ON ri.ingrediente_id = i.id " +
                    "WHERE i.nome = ?";
        
        try (Connection conn = Data.getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nomeIngrediente);
            ResultSet rs = stmt.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }
    }
}