package br.com.alura.screenmatch.produtos;

public class Produtos {
    String nome;
    double preco;

    public Produtos(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() { return nome; }

    public Double getPreco() { return preco; }

    @Override
    public String toString() {
        return "Produto: " + this.getNome() + "(R$" + this.getPreco() + ")";
    }
}
