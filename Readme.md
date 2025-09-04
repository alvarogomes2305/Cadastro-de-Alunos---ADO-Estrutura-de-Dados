# Cadastro de Alunos - ADO Estrutura de Dados

Este projeto é uma atividade de **Estrutura de Dados (ADO)** desenvolvida em **Java**, que utiliza **arrays** para armazenar e manipular dados de alunos de uma escola.

## Descrição do Projeto

O sistema permite cadastrar, pesquisar, alterar, excluir e listar alunos. Cada aluno possui os seguintes atributos:
- **Nome**
- **Série**
- **Status** (Ativo/Inativo)

O projeto é composto por três classes principais:
1. `Aluno` - representa a entidade aluno, com seus atributos e métodos de acesso.
2. `Vetor` - implementa um array de alunos e métodos para manipulação (adicionar, buscar, remover, etc.).
3. `TesteAluno` - contém o menu de interação com o usuário usando `JOptionPane`.

## Funcionalidades

- Incluir novos alunos.
- Pesquisar alunos pelo nome.
- Alterar informações de alunos existentes.
- Excluir alunos.
- Listar todos os alunos cadastrados.

## Tecnologias

- Java
- Arrays (não foi utilizado `ArrayList` ou outras APIs de coleção)

## Como Executar

1. Compile as classes `Aluno.java`, `Vetor.java` e `TesteAluno.java`.
2. Execute a classe `TesteAluno`.
3. Interaja com o menu para testar as funcionalidades.
