package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CatalogoDeFilmes catalogo = new CatalogoDeFilmes();

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Cadastrar filme");
            System.out.println("2. Cadastrar diretor e associar ao filme");
            System.out.println("3. Cadastrar ator e associar ao filme");
            System.out.println("4. Buscar filme por nome");
            System.out.println("5. Listar todos os filmes");
            System.out.println("6. Adicionar gênero a filme");
            System.out.println("7. Avaliar um filme");
            System.out.println("8. Listar filmes por ano");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome do filme: ");
                    String nomeFilme = scanner.nextLine();
                    System.out.print("Data de lançamento: ");
                    String data = scanner.nextLine();
                    System.out.print("Orçamento: ");
                    double orcamento = scanner.nextDouble();
                    scanner.nextLine(); // limpar
                    System.out.print("Descrição: ");
                    String descricao = scanner.nextLine();

                    Filme filme = new Filme(nomeFilme, data, orcamento, descricao);
                    catalogo.adicionarFilme(filme);
                    System.out.println("Filme cadastrado!");
                    break;

                case 2:
                    System.out.print("Nome do filme: ");
                    String nomeFilmeDiretor = scanner.nextLine();
                    Filme filmeDiretor = catalogo.buscarFilmePorNome(nomeFilmeDiretor);
                    if (filmeDiretor != null) {
                        System.out.print("Nome do diretor: ");
                        String nomeDiretor = scanner.nextLine();
                        System.out.print("Idade: ");
                        int idadeDiretor = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Gênero: ");
                        String generoDiretor = scanner.nextLine();
                        System.out.print("Nacionalidade: ");
                        String nacionalidadeDiretor = scanner.nextLine();

                        Diretor diretor = new Diretor(nomeDiretor, generoDiretor, nacionalidadeDiretor, idadeDiretor);
                        filmeDiretor.setDiretor(diretor);
                        System.out.println("Diretor associado.");
                    } else {
                        System.out.println("Filme não encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Nome do filme: ");
                    String nomeFilmeAtor = scanner.nextLine();
                    Filme filmeAtor = catalogo.buscarFilmePorNome(nomeFilmeAtor);
                    if (filmeAtor != null) {
                        System.out.print("Nome do ator: ");
                        String nomeAtor = scanner.nextLine();
                        System.out.print("Idade: ");
                        int idadeAtor = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Gênero: ");
                        String generoAtor = scanner.nextLine();
                        System.out.print("Nacionalidade: ");
                        String nacionalidadeAtor = scanner.nextLine();

                        Ator ator = new Ator(nomeAtor, generoAtor, nacionalidadeAtor, idadeAtor);
                        filmeAtor.adicionarAtor(ator);
                        System.out.println("Ator associado.");
                    } else {
                        System.out.println("Filme não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Nome do filme a buscar: ");
                    String busca = scanner.nextLine();
                    Filme resultado = catalogo.buscarFilmePorNome(busca);
                    if (resultado != null) {
                        resultado.exibirDetalhes();
                    } else {
                        System.out.println("Filme não encontrado.");
                    }
                    break;

                case 5:
                    catalogo.listarTodosFilmes();
                    break;

                case 6:
                    System.out.print("Nome do filme: ");
                    String nomeFilmeGenero = scanner.nextLine();
                    Filme filmeGenero = catalogo.buscarFilmePorNome(nomeFilmeGenero);
                    if (filmeGenero != null) {
                        System.out.println("Gêneros disponíveis:");
                        for (Genero g : Genero.values()) {
                            System.out.println("- " + g);
                        }
                        System.out.print("Digite o gênero a adicionar (ex: ACAO): ");
                        String generoStr = scanner.nextLine().toUpperCase();
                        try {
                            Genero genero = Genero.valueOf(generoStr);
                            filmeGenero.adicionarGenero(genero);
                            System.out.println("Gênero adicionado.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Gênero inválido.");
                        }
                    } else {
                        System.out.println("Filme não encontrado.");
                    }
                    break;

                case 7:
                    System.out.print("Nome do filme: ");
                    String nomeFilmeAvaliar = scanner.nextLine();
                    Filme filmeAvaliar = catalogo.buscarFilmePorNome(nomeFilmeAvaliar);
                    if (filmeAvaliar != null) {
                        System.out.print("Nota (0 a 10): ");
                        double nota = scanner.nextDouble();
                        scanner.nextLine();
                        filmeAvaliar.adicionarAvaliacao(nota);
                        System.out.println("Avaliação registrada.");
                    } else {
                        System.out.println("Filme não encontrado.");
                    }
                    break;

                case 8:
                    System.out.print("Digite o ano (ex: 2025): ");
                    String ano = scanner.nextLine();
                    catalogo.listarFilmesPorAno(ano);
                    break;

            }
        }
    }

}

