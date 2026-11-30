package br.edu.unicesumar;

public class Jogador {
    private String nome;
    private String posicao;
    private int numeroCamisa;

    public Jogador(String nome, String posicao, int numeroCamisa) {
        this.nome = nome;
        this.posicao = posicao;
        this.numeroCamisa = numeroCamisa;
    }

    public String getNome() {
        return nome;
    }

    public String getPosicao() {
        return posicao;
    }

    public int getNumeroCamisa() {
        return numeroCamisa;
    }

    @Override
    public String toString() {
        return "#" + numeroCamisa + " " + nome + " (" + posicao + ")";
    }
}
