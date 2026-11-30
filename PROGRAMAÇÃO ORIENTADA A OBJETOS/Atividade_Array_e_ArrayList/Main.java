package br.edu.unicesumar;

package br.edu.unicesumar;

public class Main {
    public static void main(String[] args) {
        Turma turma = new Turma(3);
        turma.matricularAluno(new Aluno(101, "Ana"));
        turma.matricularAluno(new Aluno(102, "Bruno"));
        turma.listarAlunos();

        Aluno encontrado = turma.buscarAlunoPorRa(102);
        System.out.println("Busca RA 102: " + encontrado);

        Playlist playlist = new Playlist();
        playlist.adicionarMusica(new Musica("Numb", "Linkin Park"));
        playlist.adicionarMusica(new Musica("In the End", "Linkin Park"));
    }
}
