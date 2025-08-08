package org.example;

import java.util.ArrayList;
import java.util.List;

public class Filme {
    private String nome;
    private String dataLancamento;
    private double orcamento;
    private String descricao;

    private Diretor diretor;
    private List<Ator> elenco;
    private List<Genero> generos;
    private List<Double> avaliacoes;

    public Filme(String nome, String dataLancamento, double orcamento, String descricao) {
        this.nome = nome;
        this.dataLancamento = dataLancamento;
        this.orcamento = orcamento;
        this.descricao = descricao;
        this.elenco = new ArrayList<>();
        this.generos = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
    }

    public void setDiretor(Diretor diretor) {
        this.diretor = diretor;
    }

    public void adicionarAtor(Ator ator) {
        elenco.add(ator);
    }

    public void adicionarGenero(Genero genero) {
        generos.add(genero);
    }

    public void adicionarAvaliacao(double nota) {
        if (nota >= 0 && nota <= 10) {
            avaliacoes.add(nota);
        }
    }

    public double getMediaAvaliacoes() {
        if (avaliacoes.isEmpty()) return 0;
        double soma = 0;
        for (double nota : avaliacoes) {
            soma += nota;
        }
        return soma / avaliacoes.size();
    }

    public String getAnoLancamento() {
        return dataLancamento.split("-")[0]; // se formato for "YYYY-MM-DD"
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDataLancamento(String dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public void setOrcamento(double orcamento) {
        this.orcamento = orcamento;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


    public void exibirDetalhes() {
        System.out.println("\nFilme: " + nome);
        System.out.println("Lançamento: " + dataLancamento);
        System.out.println("Orçamento: R$ " + orcamento);
        System.out.println("Descrição: " + descricao);
        System.out.println("Gêneros: " + generos);
        System.out.printf("Nota média: %.2f\n", getMediaAvaliacoes());
        if (diretor != null) {
            diretor.exibirInformacoes();
        }
        if (!elenco.isEmpty()) {
            System.out.println("Elenco:");
            for (Ator ator : elenco) {
                ator.exibirInformacoes(); // <- E AQUI TAMBÉM
            }
        }
    }
}
