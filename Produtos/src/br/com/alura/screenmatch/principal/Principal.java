package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.produtos.Produtos;
import br.com.alura.screenmatch.calculos.Saldos;
import br.com.alura.screenmatch.calculos.Carrinho;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args){
        Scanner leitura = new Scanner(System.in);
        Saldos meuSaldo = new Saldos();
        Carrinho meuCarrinho = new Carrinho();

        System.out.println("Saldo da conta:\n" + "Crédito: " + meuSaldo.getCredito() + "\n" + "Débito: " + meuSaldo.getDebito() + "\n");

        Produtos produtoUm = new Produtos("azeite", 24.99);
        Produtos produtoDois = new Produtos("Coca-cola", 15.99);
        Produtos produtoTres = new Produtos("miojo", 4.99);
        Produtos produtoQuatro = new Produtos("arroz 1kg", 14.99);
        Produtos produtoCinco = new Produtos("peito de frango 1kg", 29.99);

        ArrayList<Produtos> listaDeProdutos = new ArrayList<>();
        listaDeProdutos.add(produtoUm);
        listaDeProdutos.add(produtoDois);
        listaDeProdutos.add(produtoTres);
        listaDeProdutos.add(produtoQuatro);
        listaDeProdutos.add(produtoCinco);

        listaDeProdutos.forEach(System.out::println);

        ArrayList<Produtos> carrinho = new ArrayList<>();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n --PRODUTOS DISPONIVEIS-- \n");

            for (int i = 0; i < listaDeProdutos.size(); i++) {
                System.out.println((i + 1) + " - " + listaDeProdutos.get(i));
            }

            if (meuCarrinho.getItens().isEmpty()) {
                System.out.println("\n-- SEU CARRINHO --");
                System.out.println("Não há nada adicionado ainda");
            } else {
                System.out.println("\n-- SEU CARRINHO --");
                meuCarrinho.getItens().forEach(System.out::println);
                System.out.println("Total:" + meuCarrinho);
            }
            System.out.println("Saldo da conta: " + "Crédito: " + meuSaldo.getCredito() + " Débito: " + meuSaldo.getDebito() + "\n");

            System.out.println("\nDigite '0' para finalizar a compra");

            System.out.print("\nDigite o número do produto para adicionar ao carrinho: ");
            opcao = leitura.nextInt();

            if (opcao > 0 && opcao <= listaDeProdutos.size()) {
                Produtos produtoEscolhido = listaDeProdutos.get(opcao - 1);
                meuCarrinho.adiciona(produtoEscolhido);
                System.out.println("Item adicionado ao carrinho!");
            } else if (opcao == 0) {
                System.out.println("Forma de pagamento:\n" +
                        "1 - Débito: " + meuSaldo.getDebito() +
                        "\n2 - Crédito: " + meuSaldo.getCredito() +
                        "\n3 - Juntar Formas de Pagamento");

                int formaPagamento = leitura.nextInt();

                if (formaPagamento == 1) {
                    System.out.println("Débito selecionado");
                } else if (formaPagamento == 2) {
                    System.out.println("Crédito selecionado");
                } else if (formaPagamento == 3) {
                    System.out.println("Juntar formas de pagamento selecionado\n" +
                            "Adicione os valores à serem descontados:\n");
                    System.out.println("Débito:");
                    double valorDebito = leitura.nextDouble();
                    System.out.println("Crédito:");
                    double valorCredito = leitura.nextDouble();


                }
            }
        }

        leitura.close();
    }
}
