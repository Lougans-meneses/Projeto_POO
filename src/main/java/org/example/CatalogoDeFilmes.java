package org.example;

import java.util.ArrayList;
import java.util.List;

public class CatalogoDeFilmes {
    private List<Filme> filmes = new ArrayList<>();

    public void adicionarFilme(Filme filme) {
        filmes.add(filme);
    }

    public Filme buscarFilmePorNome(String nome) {
        for (Filme filme : filmes) {
            if (filme.getNome().equalsIgnoreCase(nome)) {
                return filme;
            }
        }
        return null;
    }

    public void listarTodosFilmes() {
        for (Filme filme : filmes) {
            filme.exibirDetalhes();
        }
    }

    public void listarFilmesPorAno(String ano) {
        for (Filme filme : filmes) {
            if (filme.getAnoLancamento().equals(ano)) {
                filme.exibirDetalhes();
            }
        }
    }
}
