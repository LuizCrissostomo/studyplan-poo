package br.edu.poo.m0045;

import br.edu.poo.m0045.util.ConexaoDB;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = ConexaoDB.getConexao()) {
            System.out.println("Conectado ao banco: " + conn.getCatalog());
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
    }
}