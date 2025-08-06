package org.example;

public class Ator extends Pessoa {
    public Ator(String nome, String genero, String nacionalidade, int idade) {
        super(nome, genero, nacionalidade, idade);
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Ator: " + getNome() +
                " | Gênero: " + getGenero() +
                " | Nacionalidade: " + getNacionalidade() +
                " | Idade: " + getIdade());
    }
}
