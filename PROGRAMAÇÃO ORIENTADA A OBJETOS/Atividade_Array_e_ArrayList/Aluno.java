package br.edu.unicesumar;

public class Aluno {
    private int ra;
    private String nome;

    public Aluno(int ra, String nome) {
        this.ra = ra;
        this.nome = nome;
    }

    public int getRa() {
        return ra;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "RA: " + ra + " | Nome: " + nome;
    }
}
