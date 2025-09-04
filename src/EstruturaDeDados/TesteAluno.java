package EstruturaDeDados;

import javax.swing.JOptionPane;

public class TesteAluno {
    public static void main(String[] args) {
        Vetor vetor = new Vetor(100); 
        int opcao;

        do {
            String menu = "===== MENU ESCOLA =====\n\n" +
                    "1 - Incluir Aluno\n" +
                    "2 - Pesquisar Aluno\n" +
                    "3 - Alterar Aluno\n" +
                    "4 - Excluir Aluno\n" +
                    "5 - Listar Alunos\n" +
                    "0 - Sair\n\n" +
                    "Escolha uma opção:";

            String input = JOptionPane.showInputDialog(menu);
            if (input == null) break;
            opcao = Integer.parseInt(input);

            switch (opcao) {
                case 1: // Incluir
                    String nome = JOptionPane.showInputDialog("Nome do aluno:");
                    String serie = JOptionPane.showInputDialog("Série do aluno:");
                    String status = JOptionPane.showInputDialog("Status (Ativo/Inativo):");
                    Aluno novo = new Aluno(nome, serie, status);
                    if (vetor.adicionar(novo)) {
                        JOptionPane.showMessageDialog(null, "Aluno cadastrado com sucesso!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Erro: limite de alunos atingido!");
                    }
                    break;

                case 2: // Pesquisar
                    String busca = JOptionPane.showInputDialog("Digite o nome do aluno para pesquisar:");
                    int pos = vetor.buscar(busca);
                    if (pos >= 0) {
                        JOptionPane.showMessageDialog(null, "Encontrado: " + vetor.getAluno(pos));
                    } else {
                        JOptionPane.showMessageDialog(null, "Aluno não encontrado.");
                    }
                    break;

                case 3: // Alterar
                    String alt = JOptionPane.showInputDialog("Digite o nome do aluno para alterar:");
                    int posAlt = vetor.buscar(alt);
                    if (posAlt >= 0) {
                        Aluno alunoAlt = vetor.getAluno(posAlt);
                        alunoAlt.setNome(JOptionPane.showInputDialog("Novo nome:", alunoAlt.getNome()));
                        alunoAlt.setSerie(JOptionPane.showInputDialog("Nova série:", alunoAlt.getSerie()));
                        alunoAlt.setStatus(JOptionPane.showInputDialog("Novo status:", alunoAlt.getStatus()));
                        JOptionPane.showMessageDialog(null, "Aluno alterado com sucesso!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Aluno não encontrado.");
                    }
                    break;

                case 4: // Excluir
                    String exc = JOptionPane.showInputDialog("Digite o nome do aluno para excluir:");
                    if (vetor.remover(exc)) {
                        JOptionPane.showMessageDialog(null, "Aluno excluído com sucesso!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Aluno não encontrado.");
                    }
                    break;

                case 5: // Listar
                    if (vetor.getTamanho() == 0) {
                        JOptionPane.showMessageDialog(null, "Nenhum aluno cadastrado.");
                    } else {
                        StringBuilder lista = new StringBuilder("Alunos cadastrados:\n\n");
                        for (int i = 0; i < vetor.getTamanho(); i++) {
                            lista.append(vetor.getAluno(i)).append("\n");
                        }
                        JOptionPane.showMessageDialog(null, lista.toString());
                    }
                    break;

                case 0:
                    JOptionPane.showMessageDialog(null, "Encerrando o programa. Até mais!");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }

        } while (opcao != 0);
    }
}
