package br.edu.poo.m0045.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Tarefa {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private int id;
    private String titulo;
    private String descricao;
    private LocalDate prazo;
    private StatusTarefa status = StatusTarefa.PENDENTE;
    private int disciplinaId;

    // Construtor vazio
    public Tarefa() {
    }

    // Para cadastrar uma tarefa nova (id gerado pelo banco, status começa PENDENTE)
    public Tarefa(String titulo, String descricao, LocalDate prazo, int disciplinaId) {
        setTitulo(titulo);
        setDescricao(descricao);
        setPrazo(prazo);
        setDisciplinaId(disciplinaId);
    }

    // Para montar uma tarefa que já veio do banco
    public Tarefa(int id, String titulo, String descricao, LocalDate prazo,
                  StatusTarefa status, int disciplinaId) {
        this(titulo, descricao, prazo, disciplinaId);
        this.id = id;
        setStatus(status);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("O título da tarefa é obrigatório.");
        }
        this.titulo = titulo.trim();
    }

    public String getDescricao() {
        return descricao;
    }

    // A descrição é opcional: vazio vira null
    public void setDescricao(String descricao) {
        this.descricao = (descricao == null || descricao.isBlank()) ? null : descricao.trim();
    }

    public LocalDate getPrazo() {
        return prazo;
    }

    public void setPrazo(LocalDate prazo) {
        if (prazo == null) {
            throw new IllegalArgumentException("O prazo da tarefa é obrigatório.");
        }
        this.prazo = prazo;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public void setStatus(StatusTarefa status) {
        if (status == null) {
            throw new IllegalArgumentException("O status da tarefa é obrigatório.");
        }
        this.status = status;
    }

    public int getDisciplinaId() {
        return disciplinaId;
    }

    public void setDisciplinaId(int disciplinaId) {
        if (disciplinaId <= 0) {
            throw new IllegalArgumentException("Escolha uma disciplina válida para a tarefa.");
        }
        this.disciplinaId = disciplinaId;
    }

    @Override
    public String toString() {
        String data = (prazo == null) ? "sem prazo" : prazo.format(FORMATO);
        return "[" + id + "] " + titulo + " - prazo " + data
                + " - " + status.getRotulo() + " (disciplina " + disciplinaId + ")";
    }
}