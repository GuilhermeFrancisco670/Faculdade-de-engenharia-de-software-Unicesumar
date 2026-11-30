package br.edu.unicesumar;

import java.util.ArrayList;
import java.util.List;

public class Time {
    private String nome;
    private List<Jogador> jogadores;

    public Time(String nome) {
        this.nome = nome;
        this.jogadores = new ArrayList<>();
    }

    public void contratarJogador(Jogador jogador) {
        if (jogador != null) {
            jogadores.add(jogador);
        }
    }

    public void exibirEscalacao() {
        System.out.println("=== Escalação: " + nome + " ===");
        for (Jogador jogador : jogadores) {
            System.out.println(jogador);
        }
    }
}
