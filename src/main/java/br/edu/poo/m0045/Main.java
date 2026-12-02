package br.edu.poo.m0045;

import br.edu.poo.m0045.dao.DisciplinaDAO;
import br.edu.poo.m0045.dao.TarefaDAO;
import br.edu.poo.m0045.model.Disciplina;
import br.edu.poo.m0045.model.StatusTarefa;
import br.edu.poo.m0045.model.Tarefa;

import java.sql.SQLException;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        DisciplinaDAO disciplinaDao = new DisciplinaDAO();
        TarefaDAO tarefaDao = new TarefaDAO();

        try {
            Disciplina d = new Disciplina("POO", "Talles", "2026.2");
            disciplinaDao.inserir(d);

            Tarefa t = new Tarefa("Entregar projeto", "CRUD com MySQL e API",
                    LocalDate.of(2026, 12, 5), d.getId());
            tarefaDao.inserir(t);
            System.out.println("Inserida: " + t);

            t.setStatus(StatusTarefa.FAZENDO);
            System.out.println("Atualizada: " + tarefaDao.atualizar(t));

            System.out.println("--- Tarefas da disciplina ---");
            for (Tarefa x : tarefaDao.listarPorDisciplina(d.getId())) {
                System.out.println(x);
            }

            
            disciplinaDao.excluir(d.getId());
            System.out.println("Tarefa ainda existe? "
                    + tarefaDao.buscarPorId(t.getId()).isPresent());

        } catch (SQLException e) {
            System.out.println("Erro de banco: " + e.getMessage());
        }
    }
}