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

    public static String validarNome(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }
        String texto = valor.trim();
        if (!texto.matches("[\\p{L} ]+")) {
            throw new IllegalArgumentException("O nome deve ter apenas letras, sem números ou símbolos.");
        }
        return texto;
    }

    public static String validarProfessor(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("O professor é obrigatório.");
        }
        String texto = valor.trim();
        if (!texto.matches("[\\p{L} ]+")) {
            throw new IllegalArgumentException("O professor deve ter apenas letras, sem números ou símbolos.");
        }
        return texto;
    }

    public static String validarSemestre(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("O semestre é obrigatório.");
        }
        String texto = valor.trim();
        if (!texto.matches("\\d{4}\\.[12]")) {
            throw new IllegalArgumentException("O semestre deve estar no formato aaaa.1 ou aaaa.2 (ex: 2026.2).");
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
        this.nome = validarNome(nome);
    }

    public String getProfessor() {
        return professor;
    }

    public void setProfessor(String professor) {
        this.professor = validarProfessor(professor);
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = validarSemestre(semestre);
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " - Prof. " + professor + " (" + semestre + ")";
    }
}