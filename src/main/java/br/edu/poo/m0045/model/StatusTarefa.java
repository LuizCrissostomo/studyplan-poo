package br.edu.poo.m0045.model;

public enum StatusTarefa {
    PENDENTE("Pendente"),
    FAZENDO("Fazendo"),
    CONCLUIDA("Concluida");

    private final String rotulo;

    StatusTarefa(String rotulo) {
        this.rotulo = rotulo;
    }

    public String getRotulo() {
        return rotulo;
    }
}
