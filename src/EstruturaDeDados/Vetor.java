package EstruturaDeDados;

public class Vetor {
    private Aluno[] alunos;
    private int tamanho;

    public Vetor(int capacidade) {
        alunos = new Aluno[capacidade];
        tamanho = 0;
    }

    public boolean adicionar(Aluno aluno) {
        if (tamanho < alunos.length) {
            alunos[tamanho] = aluno;
            tamanho++;
            return true;
        }
        return false; // vetor cheio
    }

    public int buscar(String nome) {
        for (int i = 0; i < tamanho; i++) {
            if (alunos[i].getNome().equalsIgnoreCase(nome)) {
                return i;
            }
        }
        return -1; // não encontrado
    }

    public boolean remover(String nome) {
        int posicao = buscar(nome);
        if (posicao >= 0) {
            for (int i = posicao; i < tamanho - 1; i++) {
                alunos[i] = alunos[i + 1];
            }
            alunos[tamanho - 1] = null;
            tamanho--;
            return true;
        }
        return false;
    }

    public Aluno getAluno(int pos) {
        if (pos >= 0 && pos < tamanho) {
            return alunos[pos];
        }
        return null;
    }

    public int getTamanho() {
        return tamanho;
    }
}
