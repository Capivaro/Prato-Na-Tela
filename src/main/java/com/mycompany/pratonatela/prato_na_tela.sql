-- Recriar o banco completo (CUIDADO: isso vai apagar dados existentes)
DROP DATABASE IF EXISTS prato_na_tela;
CREATE DATABASE prato_na_tela;
USE prato_na_tela;

-- Tabela de Gostos
CREATE TABLE gostos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    especificacoes TEXT,
    nota DECIMAL(3,1),
    ativo BOOLEAN DEFAULT TRUE,
    UNIQUE(nome)
);

-- Tabela de Tipos
CREATE TABLE tipos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    nota DECIMAL(3,1),
    ativo BOOLEAN DEFAULT TRUE,
    UNIQUE(nome)
);

-- Tabela de Ingredientes
CREATE TABLE ingredientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    gosto_id INT,
    desconto DECIMAL(5,2) DEFAULT 0,
    descricao TEXT,
    preco_medio DECIMAL(10,2),
    nota DECIMAL(3,1),
    ativo BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (gosto_id) REFERENCES gostos(id),
    UNIQUE(nome)
);

-- Tabela de Receitas
CREATE TABLE receitas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    tipo_id INT,
    gosto_id INT,
    descricao TEXT,
    preco_medio DECIMAL(10,2),
    nota DECIMAL(3,1),
    ativo BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (tipo_id) REFERENCES tipos(id),
    FOREIGN KEY (gosto_id) REFERENCES gostos(id),
    UNIQUE(nome)
);

-- Tabela de Ingredientes das Receitas (CORRIGIDA)
CREATE TABLE receita_ingredientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    receita_id INT,
    ingrediente_id INT,
    quantidade VARCHAR(50),
    observacoes TEXT, -- COLUNA ADICIONADA
    FOREIGN KEY (receita_id) REFERENCES receitas(id) ON DELETE CASCADE,
    FOREIGN KEY (ingrediente_id) REFERENCES ingredientes(id),
    UNIQUE(receita_id, ingrediente_id)
);