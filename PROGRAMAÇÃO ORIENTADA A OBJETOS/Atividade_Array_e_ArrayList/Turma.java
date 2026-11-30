package br.edu.unicesumar;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private List<Aluno> alunos;

    public Turma() {
        this.alunos = new ArrayList<>();
    }

    // Exercício 7: Sem contador manual e sem limite fixo pré-definido
    public void matricularAluno(Aluno aluno) {
        if (aluno != null) {
            alunos.add(aluno);
        }
    }

    // Exercício 7: Listagem com for-each
    public void listarAlunos() {
        System.out.println("=== Lista de Alunos ===");
        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }
    }

    // Exercício 8: Quantidade de alunos
    public int getNumeroDeAlunos() {
        return alunos.size();
    }

    // Exercício 8: Buscar aluno por índice com segurança
    public Aluno getAlunoNaPosicao(int indice) {
        if (indice >= 0 && indice < alunos.size()) {
            return alunos.get(indice);
        }
        return null;
    }

    // Exercício 8: Remover objeto Aluno diretamente
    public void removerAluno(Aluno aluno) {
        alunos.remove(aluno);
    }

    // Exercício 9: Busca por RA com ArrayList
    public Aluno buscarAlunoPorRa(int ra) {
        for (Aluno aluno : alunos) {
            if (aluno.getRa() == ra) {
                return aluno;
            }
        }
        return null;
    }
}
