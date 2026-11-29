CREATE DATABASE IF NOT EXISTS studyplan
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE studyplan;

CREATE TABLE IF NOT EXISTS disciplina (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    professor VARCHAR(100) NOT NULL,
    semestre VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS tarefa (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    descricao TEXT,
    prazo DATE NOT NULL,
    status ENUM('PENDENTE', 'FAZENDO', 'CONCLUIDA') NOT NULL DEFAULT 'PENDENTE',
    disciplina_id INT NOT NULL,
    CONSTRAINT fk_tarefa_disciplina
        FOREIGN KEY (disciplina_id) REFERENCES disciplina(id)
        ON DELETE CASCADE
);