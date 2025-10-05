package com.mycompany.pratonatela;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Data {
    private static final String URL = "jdbc:mysql://localhost:3306/prato_na_tela";
    private static final String USER = "root";
    private static final String PASSWORD = "2008";
    
    public static void inicializarBanco() {
        try {
            // Primeiro, conectar sem especificar o banco
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/", USER, PASSWORD);
            
            Statement stmt = conn.createStatement();
            
            // Criar banco se nao existir
            stmt.execute("CREATE DATABASE IF NOT EXISTS prato_na_tela");
            System.out.println("Banco 'prato_na_tela' criado/verificado!");
            
            // Usar o banco
            stmt.execute("USE prato_na_tela");
            
            // Criar tabelas
            criarTabelas(stmt);
            
            conn.close();
            System.out.println("Banco inicializado com sucesso!");
            
        } catch (SQLException e) {
            System.out.println("Erro ao inicializar banco: " + e.getMessage());
        }
    }
    
    private static void criarTabelas(Statement stmt) throws SQLException {
        // Tabela de Gostos
        stmt.execute("CREATE TABLE IF NOT EXISTS gostos (" +
            "id INT AUTO_INCREMENT PRIMARY KEY, " +
            "nome VARCHAR(100) NOT NULL, " +
            "especificacoes TEXT, " +
            "nota DECIMAL(3,1), " +
            "ativo BOOLEAN DEFAULT TRUE, " +
            "UNIQUE(nome))");
        
        // Tabela de Tipos
        stmt.execute("CREATE TABLE IF NOT EXISTS tipos (" +
            "id INT AUTO_INCREMENT PRIMARY KEY, " +
            "nome VARCHAR(100) NOT NULL, " +
            "descricao TEXT, " +
            "nota DECIMAL(3,1), " +
            "ativo BOOLEAN DEFAULT TRUE, " +
            "UNIQUE(nome))");
        
        // Tabela de Ingredientes
        stmt.execute("CREATE TABLE IF NOT EXISTS ingredientes (" +
            "id INT AUTO_INCREMENT PRIMARY KEY, " +
            "nome VARCHAR(100) NOT NULL, " +
            "gosto_id INT, " +
            "desconto DECIMAL(5,2) DEFAULT 0, " +
            "descricao TEXT, " +
            "preco_medio DECIMAL(10,2) DEFAULT 0, " +
            "nota DECIMAL(3,1), " +
            "ativo BOOLEAN DEFAULT TRUE, " +
            "FOREIGN KEY (gosto_id) REFERENCES gostos(id), " +
            "UNIQUE(nome))");
        
        // Tabela de Receitas
        stmt.execute("CREATE TABLE IF NOT EXISTS receitas (" +
            "id INT AUTO_INCREMENT PRIMARY KEY, " +
            "nome VARCHAR(100) NOT NULL, " +
            "tipo_id INT, " +
            "gosto_id INT, " +
            "descricao TEXT, " +
            "preco_medio DECIMAL(10,2) DEFAULT 0, " +
            "nota DECIMAL(3,1), " +
            "ativo BOOLEAN DEFAULT TRUE, " +
            "FOREIGN KEY (tipo_id) REFERENCES tipos(id), " +
            "FOREIGN KEY (gosto_id) REFERENCES gostos(id), " +
            "UNIQUE(nome))");
        
        // Tabela de Ingredientes das Receitas
        stmt.execute("CREATE TABLE IF NOT EXISTS receita_ingredientes (" +
            "id INT AUTO_INCREMENT PRIMARY KEY, " +
            "receita_id INT, " +
            "ingrediente_id INT, " +
            "quantidade VARCHAR(50), " +
            "observacoes TEXT, " +
            "FOREIGN KEY (receita_id) REFERENCES receitas(id) ON DELETE CASCADE, " +
            "FOREIGN KEY (ingrediente_id) REFERENCES ingredientes(id), " +
            "UNIQUE(receita_id, ingrediente_id))");
        
        System.out.println("✅ Tabelas criadas/verificadas!");
    }
    
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL nao encontrado", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    public static void salvarGosto(String nome, String especificacoes, Double nota) throws SQLException {
        String sql = "INSERT INTO gostos (nome, especificacoes, nota) VALUES (?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, especificacoes);
            if (nota != null) {
                stmt.setDouble(3, nota);
            } else {
                stmt.setNull(3, Types.DECIMAL);
            }
            stmt.executeUpdate();
        }
    }
    
    public static void atualizarGosto(int id, String nome, String especificacoes, Double nota) throws SQLException {
        String sql = "UPDATE gostos SET nome = ?, especificacoes = ?, nota = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, especificacoes);
            if (nota != null) {
                stmt.setDouble(3, nota);
            } else {
                stmt.setNull(3, Types.DECIMAL);
            }
            stmt.setInt(4, id);
            stmt.executeUpdate();
        }
    }
    
    public static Gosto getGostoPorNome(String nome) throws SQLException {
        String sql = "SELECT * FROM gostos WHERE nome = ? AND ativo = TRUE";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Gosto(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("especificacoes"),
                    rs.getDouble("nota")
                );
            }
        }
        return null;
    }
    

    public static void salvarTipo(String nome, String descricao, Double nota) throws SQLException {
        String sql = "INSERT INTO tipos (nome, descricao, nota) VALUES (?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, descricao);
            if (nota != null) {
                stmt.setDouble(3, nota);
            } else {
                stmt.setNull(3, Types.DECIMAL);
            }
            stmt.executeUpdate();
        }
    }
    
    public static void atualizarTipo(int id, String nome, String descricao, Double nota) throws SQLException {
        String sql = "UPDATE tipos SET nome = ?, descricao = ?, nota = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, descricao);
            if (nota != null) {
                stmt.setDouble(3, nota);
            } else {
                stmt.setNull(3, Types.DECIMAL);
            }
            stmt.setInt(4, id);
            stmt.executeUpdate();
        }
    }
    
    public static Tipo getTipoPorNome(String nome) throws SQLException {
        String sql = "SELECT * FROM tipos WHERE nome = ? AND ativo = TRUE";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Tipo(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("descricao"),
                    rs.getDouble("nota")
                );
            }
        }
        return null;
    }
    

    public static void salvarIngrediente(String nome, String gosto, Double desconto, String descricao, Double precoMedio, Double nota) throws SQLException {
        String sql = "INSERT INTO ingredientes (nome, gosto_id, desconto, descricao, preco_medio, nota) VALUES (?, (SELECT id FROM gostos WHERE nome = ?), ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, gosto);
            stmt.setDouble(3, desconto != null ? desconto : 0);
            stmt.setString(4, descricao);
            stmt.setDouble(5, precoMedio != null ? precoMedio : 0);
            if (nota != null) {
                stmt.setDouble(6, nota);
            } else {
                stmt.setNull(6, Types.DECIMAL);
            }
            stmt.executeUpdate();
        }
    }
    
    public static void atualizarIngrediente(int id, String nome, String gosto, Double desconto, String descricao, Double precoMedio, Double nota) throws SQLException {
        String sql = "UPDATE ingredientes SET nome = ?, gosto_id = (SELECT id FROM gostos WHERE nome = ?), desconto = ?, descricao = ?, preco_medio = ?, nota = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, gosto);
            stmt.setDouble(3, desconto != null ? desconto : 0);
            stmt.setString(4, descricao);
            stmt.setDouble(5, precoMedio != null ? precoMedio : 0);
            if (nota != null) {
                stmt.setDouble(6, nota);
            } else {
                stmt.setNull(6, Types.DECIMAL);
            }
            stmt.setInt(7, id);
            stmt.executeUpdate();
        }
    }
    
    public static Ingrediente getIngredientePorNome(String nome) throws SQLException {
        String sql = "SELECT i.*, g.nome as gosto_nome FROM ingredientes i LEFT JOIN gostos g ON i.gosto_id = g.id WHERE i.nome = ? AND i.ativo = TRUE";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Ingrediente(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("gosto_nome"),
                    rs.getDouble("desconto"),
                    rs.getString("descricao"),
                    rs.getDouble("preco_medio"),
                    rs.getDouble("nota")
                );
            }
        }
        return null;
    }
    

    public static void salvarReceita(String nome, String tipo, String gosto, String descricao, Double precoMedio, Double nota) throws SQLException {
        String sql = "INSERT INTO receitas (nome, tipo_id, gosto_id, descricao, preco_medio, nota) VALUES (?, (SELECT id FROM tipos WHERE nome = ?), (SELECT id FROM gostos WHERE nome = ?), ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, tipo);
            stmt.setString(3, gosto);
            stmt.setString(4, descricao);
            stmt.setDouble(5, precoMedio != null ? precoMedio : 0);
            if (nota != null) {
                stmt.setDouble(6, nota);
            } else {
                stmt.setNull(6, Types.DECIMAL);
            }
            stmt.executeUpdate();
        }
    }
    
    public static void atualizarReceita(int id, String nome, String tipo, String gosto, String descricao, Double precoMedio, Double nota) throws SQLException {
        String sql = "UPDATE receitas SET nome = ?, tipo_id = (SELECT id FROM tipos WHERE nome = ?), gosto_id = (SELECT id FROM gostos WHERE nome = ?), descricao = ?, preco_medio = ?, nota = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, tipo);
            stmt.setString(3, gosto);
            stmt.setString(4, descricao);
            stmt.setDouble(5, precoMedio != null ? precoMedio : 0);
            if (nota != null) {
                stmt.setDouble(6, nota);
            } else {
                stmt.setNull(6, Types.DECIMAL);
            }
            stmt.setInt(7, id);
            stmt.executeUpdate();
        }
    }
    
    public static Receita getReceitaPorNome(String nome) throws SQLException {
        String sql = "SELECT r.*, t.nome as tipo_nome, g.nome as gosto_nome FROM receitas r LEFT JOIN tipos t ON r.tipo_id = t.id LEFT JOIN gostos g ON r.gosto_id = g.id WHERE r.nome = ? AND r.ativo = TRUE";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Receita receita = new Receita(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("tipo_nome"),
                    rs.getString("gosto_nome"),
                    rs.getString("descricao"),
                    rs.getDouble("preco_medio"),
                    rs.getDouble("nota")
                );
                
                // Carregar ingredientes da receita
                List<IngredienteReceita> ingredientes = getIngredientesReceita(receita.getId());
                receita.setIngredientes(ingredientes);
                
                return receita;
            }
        }
        return null;
    }
    

public static void adicionarIngredienteReceita(int receitaId, String nomeIngrediente, String quantidade, String observacoes) throws SQLException {
    String sql = "INSERT INTO receita_ingredientes (receita_id, ingrediente_id, quantidade) VALUES (?, (SELECT id FROM ingredientes WHERE nome = ?), ?)";
    try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, receitaId);
        stmt.setString(2, nomeIngrediente);
        stmt.setString(3, quantidade);
        stmt.executeUpdate();
    }
}
    
    public static void removerIngredienteReceita(int receitaId, int ingredienteId) throws SQLException {
        String sql = "DELETE FROM receita_ingredientes WHERE receita_id = ? AND ingrediente_id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, receitaId);
            stmt.setInt(2, ingredienteId);
            stmt.executeUpdate();
        }
    }
    
public static List<IngredienteReceita> getIngredientesReceita(int receitaId) throws SQLException {
    List<IngredienteReceita> ingredientes = new ArrayList<>();
    String sql = "SELECT ri.id, i.nome, ri.quantidade " + 
                 "FROM receita_ingredientes ri " +
                 "JOIN ingredientes i ON ri.ingrediente_id = i.id " +
                 "WHERE ri.receita_id = ? AND i.ativo = TRUE";
    try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, receitaId);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            IngredienteReceita ingrediente = new IngredienteReceita(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("quantidade"),
                "" // String vazia para observacoes
            );
            ingredientes.add(ingrediente);
        }
    }
    return ingredientes;
}
    
    public static void limparIngredientesReceita(int receitaId) throws SQLException {
        String sql = "DELETE FROM receita_ingredientes WHERE receita_id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, receitaId);
            stmt.executeUpdate();
        }
    }
    
    public static List<String> getGostos() throws SQLException {
        List<String> gostos = new ArrayList<>();
        String sql = "SELECT nome FROM gostos WHERE ativo = TRUE ORDER BY nome";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                gostos.add(rs.getString("nome"));
            }
        }
        return gostos;
    }
    
    public static List<String> getTipos() throws SQLException {
        List<String> tipos = new ArrayList<>();
        String sql = "SELECT nome FROM tipos WHERE ativo = TRUE ORDER BY nome";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                tipos.add(rs.getString("nome"));
            }
        }
        return tipos;
    }
    
    public static List<String> getIngredientes() throws SQLException {
        List<String> ingredientes = new ArrayList<>();
        String sql = "SELECT nome FROM ingredientes WHERE ativo = TRUE ORDER BY nome";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                ingredientes.add(rs.getString("nome"));
            }
        }
        return ingredientes;
    }
    
    public static List<String> getReceitasNomes() throws SQLException {
        List<String> receitas = new ArrayList<>();
        String sql = "SELECT nome FROM receitas WHERE ativo = TRUE ORDER BY nome";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                receitas.add(rs.getString("nome"));
            }
        }
        return receitas;
    }
    
    public static List<Receita> getReceitas(String filtroTipo, String filtroGosto, Double notaMinima, Double precoMaximo) throws SQLException {
        List<Receita> receitas = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT r.*, t.nome as tipo_nome, g.nome as gosto_nome FROM receitas r LEFT JOIN tipos t ON r.tipo_id = t.id LEFT JOIN gostos g ON r.gosto_id = g.id WHERE r.ativo = TRUE");
        
        List<Object> params = new ArrayList<>();
        
        if (filtroTipo != null && !filtroTipo.isEmpty()) {
            sql.append(" AND t.nome = ?");
            params.add(filtroTipo);
        }
        
        if (filtroGosto != null && !filtroGosto.isEmpty()) {
            sql.append(" AND g.nome = ?");
            params.add(filtroGosto);
        }
        
        if (notaMinima != null) {
            sql.append(" AND r.nota >= ?");
            params.add(notaMinima);
        }
        
        if (precoMaximo != null) {
            sql.append(" AND r.preco_medio <= ?");
            params.add(precoMaximo);
        }
        
        sql.append(" ORDER BY r.nome");
        
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Receita receita = new Receita(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("tipo_nome"),
                    rs.getString("gosto_nome"),
                    rs.getString("descricao"),
                    rs.getDouble("preco_medio"),
                    rs.getDouble("nota")
                );
                

                List<IngredienteReceita> ingredientes = getIngredientesReceita(receita.getId());
                receita.setIngredientes(ingredientes);
                
                receitas.add(receita);
            }
        }
        return receitas;
    }
    

    public static boolean isGostoEmUso(String nomeGosto) throws SQLException {
        String sql = "SELECT COUNT(*) FROM ingredientes WHERE gosto_id = (SELECT id FROM gostos WHERE nome = ?) AND ativo = TRUE";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nomeGosto);
            ResultSet rs = stmt.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }
    }
    
    public static boolean isTipoEmUso(String nomeTipo) throws SQLException {
        String sql = "SELECT COUNT(*) FROM receitas WHERE tipo_id = (SELECT id FROM tipos WHERE nome = ?) AND ativo = TRUE";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nomeTipo);
            ResultSet rs = stmt.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }
    }
    
    public static boolean excluirReceita(String nome) throws SQLException {
        String sql = "UPDATE receitas SET ativo = FALSE WHERE nome = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            return stmt.executeUpdate() > 0;
        }
    }
    
    public static boolean excluirIngrediente(String nome) throws SQLException {
        String sql = "UPDATE ingredientes SET ativo = FALSE WHERE nome = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            return stmt.executeUpdate() > 0;
        }
    }
    
    public static boolean excluirGosto(String nome) throws SQLException {
        String sql = "UPDATE gostos SET ativo = FALSE WHERE nome = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            return stmt.executeUpdate() > 0;
        }
    }
    
    public static boolean excluirTipo(String nome) throws SQLException {
        String sql = "UPDATE tipos SET ativo = FALSE WHERE nome = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            return stmt.executeUpdate() > 0;
        }
    }
}