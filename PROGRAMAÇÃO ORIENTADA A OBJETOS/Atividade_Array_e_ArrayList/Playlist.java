package br.edu.unicesumar;

public class Playlist {
    private static final int CAPACIDADE_MAXIMA = 20;
    private Musica[] musicas;
    private int proximaPosicaoLivre;

    public Playlist() {
        this.musicas = new Musica[CAPACIDADE_MAXIMA];
        this.proximaPosicaoLivre = 0;
    }

    public void adicionarMusica(Musica musica) {
        if (musica == null) {
            System.out.println("Música inválida.");
            return;
        }
        if (proximaPosicaoLivre < musicas.length) {
            musicas[proximaPosicaoLivre] = musica;
            proximaPosicaoLivre++;
            System.out.println("Adicionada à playlist: " + musica);
        } else {
            System.out.println("Playlist cheia! Limite de " + CAPACIDADE_MAXIMA + " músicas atingido.");
        }
    }
}
