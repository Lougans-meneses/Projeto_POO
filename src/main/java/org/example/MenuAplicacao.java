package org.example;

import java.util.Scanner;

public class MenuAplicacao {
    private CatalogoDeFilmes catalogo;
    private Scanner scanner;

    public MenuAplicacao() {
        catalogo = new CatalogoDeFilmes();
        scanner = new Scanner(System.in);
        carregarDadosIniciais(); // Adiciona filmes/diretores/atores fictícios
    }

    public void iniciar() {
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
            System.out.println("9. Editar filme");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrarFilme();
                case 2 -> cadastrarDiretor();
                case 3 -> cadastrarAtor();
                case 4 -> buscarFilme();
                case 5 -> catalogo.listarTodosFilmes();
                case 6 -> adicionarGenero();
                case 7 -> avaliarFilme();
                case 8 -> listarPorAno();
                case 9 -> editarFilme();
                case 0 -> {
                    System.out.println("Saindo...");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void carregarDadosIniciais() {
        // Filme 1
        Filme filme1 = new Filme("O Código Java", "2024-11-15", 5000000, "Um suspense sobre programação orientada a objetos.");
        Diretor diretor1 = new Diretor("João Silva", "Masculino", "Brasileiro", 45);
        Ator ator1_1 = new Ator("Maria Souza", "Feminino", "Brasileira", 30);
        Ator ator1_2 = new Ator("Carlos Lima", "Masculino", "Brasileiro", 35);
        filme1.setDiretor(diretor1);
        filme1.adicionarAtor(ator1_1);
        filme1.adicionarAtor(ator1_2);
        filme1.adicionarGenero(Genero.SUSPENSE);
        filme1.adicionarAvaliacao(8.5);
        catalogo.adicionarFilme(filme1);

        // Filme 2
        Filme filme2 = new Filme("A Volta dos Bits", "2023-06-10", 3500000, "Ação frenética no mundo da computação.");
        Diretor diretor2 = new Diretor("Ana Ribeiro", "Feminino", "Portuguesa", 40);
        Ator ator2_1 = new Ator("Pedro Costa", "Masculino", "Português", 33);
        filme2.setDiretor(diretor2);
        filme2.adicionarAtor(ator2_1);
        filme2.adicionarGenero(Genero.ACAO);
        filme2.adicionarAvaliacao(7.9);
        catalogo.adicionarFilme(filme2);

        // Filme 3
        Filme filme3 = new Filme("Códigos do Coração", "2022-02-14", 2000000, "Um romance entre dois programadores.");
        Diretor diretor3 = new Diretor("Laura Mendes", "Feminino", "Brasileira", 38);
        Ator ator3_1 = new Ator("Juliana Paiva", "Feminino", "Brasileira", 28);
        filme3.setDiretor(diretor3);
        filme3.adicionarAtor(ator3_1);
        filme3.adicionarGenero(Genero.ROMANCE);
        filme3.adicionarAvaliacao(8.1);
        catalogo.adicionarFilme(filme3);

        // Filme 4
        Filme filme4 = new Filme("Erro 404", "2025-01-25", 4200000, "Drama sobre um bug que mudou vidas.");
        Diretor diretor4 = new Diretor("Miguel Torres", "Masculino", "Espanhol", 50);
        Ator ator4_1 = new Ator("Luiz Henrique", "Masculino", "Brasileiro", 36);
        filme4.setDiretor(diretor4);
        filme4.adicionarAtor(ator4_1);
        filme4.adicionarGenero(Genero.DRAMA);
        filme4.adicionarAvaliacao(7.4);
        catalogo.adicionarFilme(filme4);

        // Filme 5
        Filme filme5 = new Filme("Byte Assassino", "2023-10-31", 6000000, "Terror no mundo dos algoritmos.");
        Diretor diretor5 = new Diretor("Clara Martins", "Feminino", "Brasileira", 42);
        Ator ator5_1 = new Ator("Fernando Rocha", "Masculino", "Brasileiro", 39);
        filme5.setDiretor(diretor5);
        filme5.adicionarAtor(ator5_1);
        filme5.adicionarGenero(Genero.TERROR);
        filme5.adicionarAvaliacao(6.9);
        catalogo.adicionarFilme(filme5);
    }


    private void cadastrarFilme() {
        System.out.print("Nome do filme: ");
        String nomeFilme = scanner.nextLine();
        System.out.print("Data de lançamento: ");
        String data = scanner.nextLine();
        System.out.print("Orçamento: ");
        double orcamento = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        Filme filme = new Filme(nomeFilme, data, orcamento, descricao);
        catalogo.adicionarFilme(filme);
        System.out.println("Filme cadastrado!");
    }

    private void cadastrarDiretor() {
        System.out.print("Nome do filme: ");
        String nomeFilmeDiretor = scanner.nextLine();
        Filme filmeDiretor = catalogo.buscarFilmePorNome(nomeFilmeDiretor);
        if (filmeDiretor != null) {
            System.out.print("Nome do diretor: ");
            String nomeDiretor = scanner.nextLine();
            System.out.print("Idade: ");
            int idade = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Gênero: ");
            String genero = scanner.nextLine();
            System.out.print("Nacionalidade: ");
            String nacionalidade = scanner.nextLine();

            Diretor diretor = new Diretor(nomeDiretor, genero, nacionalidade, idade);
            filmeDiretor.setDiretor(diretor);
            System.out.println("Diretor associado.");
        } else {
            System.out.println("Filme não encontrado.");
        }
    }

    private void cadastrarAtor() {
        System.out.print("Nome do filme: ");
        String nomeFilmeAtor = scanner.nextLine();
        Filme filmeAtor = catalogo.buscarFilmePorNome(nomeFilmeAtor);
        if (filmeAtor != null) {
            System.out.print("Nome do ator: ");
            String nome = scanner.nextLine();
            System.out.print("Idade: ");
            int idade = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Gênero: ");
            String genero = scanner.nextLine();
            System.out.print("Nacionalidade: ");
            String nacionalidade = scanner.nextLine();

            Ator ator = new Ator(nome, genero, nacionalidade, idade);
            filmeAtor.adicionarAtor(ator);
            System.out.println("Ator associado.");
        } else {
            System.out.println("Filme não encontrado.");
        }
    }

    private void buscarFilme() {
        System.out.print("Nome do filme a buscar: ");
        String busca = scanner.nextLine();
        Filme resultado = catalogo.buscarFilmePorNome(busca);
        if (resultado != null) {
            resultado.exibirDetalhes();
        } else {
            System.out.println("Filme não encontrado.");
        }
    }

    private void adicionarGenero() {
        System.out.print("Nome do filme: ");
        String nomeFilme = scanner.nextLine();
        Filme filme = catalogo.buscarFilmePorNome(nomeFilme);
        if (filme != null) {
            System.out.println("Gêneros disponíveis:");
            for (Genero g : Genero.values()) {
                System.out.println("- " + g);
            }
            System.out.print("Digite o gênero a adicionar (ex: ACAO): ");
            String generoStr = scanner.nextLine().toUpperCase();
            try {
                Genero genero = Genero.valueOf(generoStr);
                filme.adicionarGenero(genero);
                System.out.println("Gênero adicionado.");
            } catch (IllegalArgumentException e) {
                System.out.println("Gênero inválido.");
            }
        } else {
            System.out.println("Filme não encontrado.");
        }
    }

    private void avaliarFilme() {
        System.out.print("Nome do filme: ");
        String nome = scanner.nextLine();
        Filme filme = catalogo.buscarFilmePorNome(nome);
        if (filme != null) {
            System.out.print("Nota (0 a 10): ");
            double nota = scanner.nextDouble();
            scanner.nextLine();
            filme.adicionarAvaliacao(nota);
            System.out.println("Avaliação registrada.");
        } else {
            System.out.println("Filme não encontrado.");
        }
    }

    private void listarPorAno() {
        System.out.print("Digite o ano (ex: 2025): ");
        String ano = scanner.nextLine();
        catalogo.listarFilmesPorAno(ano);
    }

    private void editarFilme() {
        System.out.print("Digite o nome do filme que deseja editar: ");
        String nome = scanner.nextLine();

        Filme filme = catalogo.buscarFilmePorNome(nome);
        if (filme == null) {
            System.out.println("Filme não encontrado.");
            return;
        }

        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- Editar Filme: " + filme.getNome() + " ---");
            System.out.println("1. Alterar nome");
            System.out.println("2. Alterar data de lançamento");
            System.out.println("3. Alterar orçamento");
            System.out.println("4. Alterar descrição");
            System.out.println("5. Alterar diretor");
            System.out.println("6. Adicionar ator");
            System.out.println("7. Adicionar gênero");
            System.out.println("8. Adicionar avaliação");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Novo nome: ");
                    filme.setNome(scanner.nextLine());
                }
                case 2 -> {
                    System.out.print("Nova data de lançamento: ");
                    filme.setDataLancamento(scanner.nextLine());
                }
                case 3 -> {
                    System.out.print("Novo orçamento: ");
                    filme.setOrcamento(scanner.nextDouble());
                    scanner.nextLine();
                }
                case 4 -> {
                    System.out.print("Nova descrição: ");
                    filme.setDescricao(scanner.nextLine());
                }
                case 5 -> {
                    System.out.print("Nome do diretor: ");
                    String nomeDiretor = scanner.nextLine();
                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Gênero: ");
                    String genero = scanner.nextLine();
                    System.out.print("Nacionalidade: ");
                    String nacionalidade = scanner.nextLine();

                    Diretor novoDiretor = new Diretor(nomeDiretor, genero, nacionalidade, idade);
                    filme.setDiretor(novoDiretor);
                    System.out.println("Diretor atualizado.");
                }
                case 6 -> {
                    System.out.print("Nome do ator: ");
                    String nomeAtor = scanner.nextLine();
                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Gênero: ");
                    String genero = scanner.nextLine();
                    System.out.print("Nacionalidade: ");
                    String nacionalidade = scanner.nextLine();

                    Ator ator = new Ator(nomeAtor, genero, nacionalidade, idade);
                    filme.adicionarAtor(ator);
                    System.out.println("Ator adicionado.");
                }
                case 7 -> {
                    System.out.println("Gêneros disponíveis:");
                    for (Genero g : Genero.values()) {
                        System.out.println("- " + g);
                    }
                    System.out.print("Digite o gênero a adicionar: ");
                    String generoStr = scanner.nextLine().toUpperCase();
                    try {
                        Genero genero = Genero.valueOf(generoStr);
                        filme.adicionarGenero(genero);
                        System.out.println("Gênero adicionado.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Gênero inválido.");
                    }
                }
                case 8 -> {
                    System.out.print("Nota (0 a 10): ");
                    double nota = scanner.nextDouble();
                    scanner.nextLine();
                    filme.adicionarAvaliacao(nota);
                    System.out.println("Avaliação registrada.");
                }
                case 0 -> continuar = false;
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}
