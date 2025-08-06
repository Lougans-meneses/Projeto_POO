package org.example;

public class Diretor extends Pessoa {
    public Diretor(String nome, String genero, String nacionalidade, int idade) {
        super(nome, genero, nacionalidade, idade);
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Diretor: " + getNome() +
                " | Gênero: " + getGenero() +
                " | Nacionalidade: " + getNacionalidade() +
                " | Idade: " + getIdade());
    }
}
