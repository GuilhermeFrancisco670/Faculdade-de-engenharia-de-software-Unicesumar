public class Turma {
    private Aluno[] alunos;
    private int proximaPosicaoLivre;

    public Turma(int capacidadeMaxima) {
        this.alunos = new Aluno[capacidadeMaxima];
        this.proximaPosicaoLivre = 0;
    }

    // Exercício 1: Matricular aluno com verificação de limite
    public void matricularAluno(Aluno aluno) {
        if (aluno == null) {
            System.out.println("Aluno inválido (nulo).");
            return;
        }
        if (proximaPosicaoLivre < alunos.length) {
            alunos[proximaPosicaoLivre] = aluno;
            proximaPosicaoLivre++;
            System.out.println("Aluno matriculado: " + aluno.getNome());
        } else {
            System.out.println("Turma cheia! Não foi possível matricular " + aluno.getNome());
        }
    }

    // Exercício 1: Listar alunos apenas até proximaPosicaoLivre
    public void listarAlunos() {
        System.out.println("=== Lista de Alunos ===");
        for (int i = 0; i < proximaPosicaoLivre; i++) {
            System.out.println(alunos[i]);
        }
    }

    // Exercício 2: Buscar aluno por RA nas posições preenchidas
    public Aluno buscarAlunoPorRa(int ra) {
        for (int i = 0; i < proximaPosicaoLivre; i++) {
            if (alunos[i].getRa() == ra) {
                return alunos[i];
            }
        }
        return null;
    }
}
