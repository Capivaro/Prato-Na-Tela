package com.mycompany.pratonatela;

import javax.swing.*;
import java.sql.Connection;

public class main {
    public static void main(String[] args) {
        System.out.println("Inicializando banco de dados...");
        Data.inicializarBanco();
        
        try {
            Connection conn = Data.getConnection();
            System.out.println("Conectado ao banco de dados com sucesso!");
            conn.close();
            
        } catch (Exception e) {
            System.out.println("Erro ao conectar com o banco: " + e.getMessage());
            JOptionPane.showMessageDialog(null, 
                "Erro grave de conexao!\n" +
                "Verifique se o MySQL esta instalado e rodando.\n\n" +
                "Erro: " + e.getMessage(), 
                "Erro de Conexao", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Iniciar aplicacao
        javax.swing.SwingUtilities.invokeLater(() -> {
            new Screen().setVisible(true);
        });
    }
}