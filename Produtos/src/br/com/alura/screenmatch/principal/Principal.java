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

        Produtos produtoUm = new Produtos("camarão paulista(porção)", 50);
        Produtos produtoDois = new Produtos("Coca-cola 1L", 20);
        Produtos produtoTres = new Produtos("batata+bacon(porção)", 35);
        Produtos produtoQuatro = new Produtos("peixe(porção)", 50);
        Produtos produtoCinco = new Produtos("peito de frango(prato)", 45);

        ArrayList<Produtos> listaDeProdutos = new ArrayList<>();
        listaDeProdutos.add(produtoUm);
        listaDeProdutos.add(produtoDois);
        listaDeProdutos.add(produtoTres);
        listaDeProdutos.add(produtoQuatro);
        listaDeProdutos.add(produtoCinco);

        listaDeProdutos.forEach(System.out::println);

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
            System.out.println("Saldo da conta: " + "Crédito: " + meuSaldo.getCredito() + " Débito: " + meuSaldo.getDebito());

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
                    System.out.println("Confirme sua compra: s[sim] n[não]");
                    String confirm = leitura.next();
                    if ("s".equalsIgnoreCase(confirm)) {
                        if (meuCarrinho.getTotal() > meuSaldo.getDebito()) {
                            System.out.println("Sua conta débito não possui saldo suficiente, compra recusada!");
                        } else {
                            System.out.println("Compra confirmada!");
                            double novoSaldo = meuSaldo.getDebito() - meuCarrinho.getTotal();
                            meuSaldo.setDebito(novoSaldo);
                        }
                        System.out.println("Saldo atual: R$" + meuSaldo.getDebito());
                    } else if ("n".equalsIgnoreCase(confirm)) {
                        System.out.println("Compra cancelada.");
                    } else {
                        System.out.println("Opção inválida. Digite apenas S ou N.");
                    }

                } else if (formaPagamento == 2) {
                    System.out.println("Crédito selecionado");
                    System.out.println("Gostaria de adicionar um valor a mais?");

                    System.out.println("Confirme sua compra: s[sim] n[não]");
                    String confirm = leitura.next();
                    if ("s".equalsIgnoreCase(confirm)) {
                        if (meuCarrinho.getTotal() > meuSaldo.getCredito()) {
                            System.out.println("Você não possui crédito suficiente, compra recusada!");
                        } else {
                        System.out.println("Compra confirmada!");
                        double novoSaldo = meuSaldo.getCredito() - meuCarrinho.getTotal();
                        meuSaldo.setCredito(novoSaldo);
                        System.out.println("Saldo atual: R$" + meuSaldo.getCredito());
                        }
                    } else if ("n".equalsIgnoreCase(confirm)) {
                        System.out.println("Compra cancelada.");
                    } else {
                        System.out.println("Opção inválida. Digite apenas S ou N.");
                    }

                } else if (formaPagamento == 3) {
                    System.out.println("Juntar formas de pagamento selecionado\n Adicione os valores à serem descontados:\n Débito:");
                    double valorDebito = leitura.nextDouble();
                    System.out.println("Crédito:");
                    double valorCredito = leitura.nextDouble();

                    if (valorDebito + valorCredito == meuCarrinho.getTotal()) {
                        System.out.println("Confirme sua compra: s[sim] n[não]");
                        String confirm = leitura.next();
                         if("s".equalsIgnoreCase(confirm)) {
                             System.out.println("Compra aprovada!");
                             double novoSaldoCredito = meuSaldo.getCredito() - valorCredito;
                             meuSaldo.setCredito(novoSaldoCredito);
                             double novoSaldoDebito = meuSaldo.getDebito() - valorDebito;
                             meuSaldo.setDebito(novoSaldoDebito);
                             System.out.println("Saldo atual:" + "Crédito: R$" + meuSaldo.getCredito() + " Débito: R$" + meuSaldo.getDebito());
                         } else if ("n".equalsIgnoreCase(confirm)) {
                             System.out.println("Compra cancelada!");
                         } else {
                             System.out.println("opção inválida!");
                         }
                    } else if (valorDebito + valorCredito > meuCarrinho.getTotal()) {
                        System.out.println("Valor excedente adicionado! deseja proceguir? s[sim] n[não]");
                        String confirm = leitura.next();
                        if ("s".equalsIgnoreCase(confirm)) {
                            double excedente = (valorCredito + valorDebito) - meuCarrinho.getTotal();
                            System.out.println("De onde o excedente será descontado?\n 1 - Débito\n 2-Crédito");
                            int formaExcedente = leitura.nextInt();
                            if (formaExcedente == 1) {
                                double novoSaldoDebito = meuSaldo.getDebito() - valorDebito;
                                meuSaldo.setDebito(novoSaldoDebito);
                                double novoSaldoCredito = meuSaldo.getCredito() - valorCredito;
                                meuSaldo.setCredito(novoSaldoCredito);
                                System.out.println("Compra aprovada! Excedente: R$" + excedente + " Débito");
                                System.out.println("Saldo atual: Crédito: R$" + meuSaldo.getCredito() + " Débito: R$" + meuSaldo.getDebito());
                            } else if (formaExcedente == 2) {
                                double novoSaldoCredito = meuSaldo.getCredito() - valorCredito;
                                double novoSaldoDebito = meuSaldo.getDebito() - valorDebito;
                                meuSaldo.setDebito(novoSaldoDebito);
                                meuSaldo.setCredito(novoSaldoCredito);
                                System.out.println("Compra aprovada! Excedente: R$" + excedente + " Crédito");
                                System.out.println("Saldo atual: Crédito: R$" + meuSaldo.getCredito() + " Débito: R$" + meuSaldo.getDebito());
                            } else {
                                System.out.println("Digite apenas as opções disponiveis!");
                            }
                        } else if ("n".equalsIgnoreCase(confirm)) {
                            System.out.println("Compra cancelada!");
                        }
                    } else if (valorDebito > meuSaldo.getDebito()) {
                        System.out.println("Sua conta débito não possui saldo suficiente, compra recusada!");
                    } else if (valorCredito > meuSaldo.getCredito()) {
                        System.out.println("Você não possui crédito suficiente, compra recusada!");
                    } else {
                        System.out.println("Compra recusada! Digite os valores corretamente");
                    }

                } else {
                    System.out.println("Digite apenas as opções disponiveis!");
                }
            }
        }

        leitura.close();
    }
}
