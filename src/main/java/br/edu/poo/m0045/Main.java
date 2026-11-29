package br.edu.poo.m0045;

import br.edu.poo.m0045.model.Disciplina;
import br.edu.poo.m0045.util.ConexaoDB;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        // Teste da classe Disciplina
        Disciplina d = new Disciplina("POO", "Talles", "2026.2");
        System.out.println(d);

        try {
            new Disciplina("", "Talles", "2026.2");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // Teste da conexão com o banco
        try (Connection conn = ConexaoDB.getConexao()) {
            System.out.println("Conectado ao banco: " + conn.getCatalog());
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
    }
}