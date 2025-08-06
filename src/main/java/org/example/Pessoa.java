package org.example;

public abstract class Pessoa {
    private String nome;
    private String genero;
    private String nacionalidade;
    private int idade;

    public Pessoa(String nome, String genero, String nacionalidade, int idade) {
        this.nome = nome;
        this.genero = genero;
        this.nacionalidade = nacionalidade;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public String getGenero() {
        return genero;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public int getIdade() {
        return idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public abstract void exibirInformacoes();
}
