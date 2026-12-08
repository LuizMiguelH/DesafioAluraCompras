package br.com.alura.screenmatch.calculos;
import br.com.alura.screenmatch.produtos.Produtos;
import java.util.ArrayList;

public class Carrinho {
    private double total;

    private ArrayList<Produtos> itens = new ArrayList<>();

    public void adiciona(Produtos produto){
        this.itens.add(produto);
        this.total += produto.getPreco();
    }

    public ArrayList<Produtos> getItens() {
        return this.itens;
    }

    public double getTotal() {
        return this.total;
    }

    @Override
    public String toString() {
        return String.format("R$ %.2f", this.getTotal());
    }
}