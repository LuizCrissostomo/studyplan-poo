package br.edu.poo.m0045.model;

public class Disciplina {

    private int id;
    private String nome;
    private String professor;
    private String semestre;

    public Disciplina() {
    }

    public Disciplina(String nome, String professor, String semestre) {
        setNome(nome);
        setProfessor(professor);
        setSemestre(semestre);
    }

    public Disciplina(int id, String nome, String professor, String semestre) {
        this(nome, professor, semestre);
        this.id = id;
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("O campo " + campo + " é obrigatório.");
        }
        String texto = valor.trim();
        if (!texto.matches(".*\\p{L}.*")) {
            throw new IllegalArgumentException("O campo " + campo + " deve conter letras.");
        }
        return texto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = validarTexto(nome, "nome");
    }

    public String getProfessor() {
        return professor;
    }

    public void setProfessor(String professor) {
        this.professor = validarTexto(professor, "professor");
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        if (semestre == null || semestre.isBlank()) {
            throw new IllegalArgumentException("O campo semestre é obrigatório.");
        }
        String texto = semestre.trim();
        if (!texto.matches("\\d{4}\\.[12]")) {
            throw new IllegalArgumentException("O semestre deve estar no formato aaaa.1 ou aaaa.2 (ex: 2026.2).");
        }
        this.semestre = texto;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " - Prof. " + professor + " (" + semestre + ")";
    }
}