package app;

import java.util.Scanner;
import model.Produto;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Produto produto = new Produto();

        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Criar produto");
            System.out.println("2 - Adicionar estoque");
            System.out.println("3 - Remover estoque");
            System.out.println("4 - Mostrar produto");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();

                    System.out.print("Estoque: ");
                    int estoque = sc.nextInt();

                    produto = new Produto(id, nome, preco, estoque);
                    System.out.println("Produto criado!");
                    break;

                case 2:
                    System.out.print("Quantidade: ");
                    int add = sc.nextInt();
                    produto.adicionarEstoque(add);
                    break;

                case 3:
                    System.out.print("Quantidade: ");
                    int rem = sc.nextInt();
                    produto.removerEstoque(rem);
                    break;

                case 4:
                    System.out.println(produto);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}