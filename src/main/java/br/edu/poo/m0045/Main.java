package br.edu.poo.m0045;

import br.edu.poo.m0045.dao.DisciplinaDAO;
import br.edu.poo.m0045.model.Disciplina;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        DisciplinaDAO dao = new DisciplinaDAO();

        try {
            Disciplina d = new Disciplina("POO", "Talles", "2026.2");
            dao.inserir(d);
            System.out.println("Inserida: " + d);

            System.out.println("--- Lista ---");
            for (Disciplina x : dao.listar()) {
                System.out.println(x);
            }

            d.setSemestre("2026.1");
            System.out.println("Atualizada: " + dao.atualizar(d));

            dao.buscarPorId(d.getId())
                    .ifPresent(x -> System.out.println("Encontrada: " + x));

            System.out.println("Excluida: " + dao.excluir(d.getId()));
            System.out.println("Ainda existe? " + dao.buscarPorId(d.getId()).isPresent());

        } catch (SQLException e) {
            System.out.println("Erro de banco: " + e.getMessage());
        }
    }
}