package br.edu.poo.m0045.model;

public class Disciplina {

    private int id;
    private String nome;
    private String professor;
    private String semestre;

    // Construtor vazio
    public Disciplina() {
    }

    // Para cadastrar uma disciplina nova (o id quem gera é o banco)
    public Disciplina(String nome, String professor, String semestre) {
        setNome(nome);
        setProfessor(professor);
        setSemestre(semestre);
    }

    // Para montar uma disciplina que já veio do banco (com id)
    public Disciplina(int id, String nome, String professor, String semestre) {
        this(nome, professor, semestre);
        this.id = id;
    }

    // Validação: texto não pode ser nulo nem vazio
    private static String validar(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("O campo " + campo + " é obrigatório.");
        }
        return valor.trim();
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
        this.nome = validar(nome, "nome");
    }

    public String getProfessor() {
        return professor;
    }

    public void setProfessor(String professor) {
        this.professor = validar(professor, "professor");
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = validar(semestre, "semestre");
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " - Prof. " + professor + " (" + semestre + ")";
    }
}