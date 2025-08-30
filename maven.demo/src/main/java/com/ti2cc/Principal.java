package com.ti2cc;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        DAO dao = new DAO();
        dao.conectar();

        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1 - Listar produtos");
            System.out.println("2 - Inserir produto");
            System.out.println("3 - Atualizar produto");
            System.out.println("4 - Excluir produto");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao) {
                case 1: // Listar
                    Produto[] produtos = dao.getProdutos();
                    if (produtos != null && produtos.length > 0) {
                        System.out.println("==== Produtos cadastrados ====");
                        for (Produto p : produtos) {
                            System.out.println(p.toString());
                        }
                    } else {
                        System.out.println("Nenhum produto encontrado.");
                    }
                    break;

                case 2: // Inserir
                    System.out.print("Número: ");
                    int numero = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Preço: ");
                    float preco = sc.nextFloat();
                    System.out.print("Quantidade: ");
                    int quantidade = sc.nextInt();
                    sc.nextLine();

                    Produto novoProduto = new Produto(numero, nome, preco, quantidade);
                    if (dao.inserirProduto(novoProduto)) {
                        System.out.println("Produto inserido com sucesso!");
                    } else {
                        System.out.println("Erro ao inserir produto.");
                    }
                    break;

                case 3: // Atualizar
                    System.out.print("Número do produto a atualizar: ");
                    int numAtualizar = sc.nextInt();
                    sc.nextLine();

                    Produto[] todosProdutos = dao.getProdutos();
                    Produto prodAtualizar = null;
                    if (todosProdutos != null) {
                        for (Produto p : todosProdutos) {
                            if (p.getNumero() == numAtualizar) {
                                prodAtualizar = p;
                                break;
                            }
                        }
                    }

                    if (prodAtualizar != null) {
                        System.out.print("Novo nome (" + prodAtualizar.getNome() + "): ");
                        String novoNome = sc.nextLine();
                        System.out.print("Novo preço (" + prodAtualizar.getPreco() + "): ");
                        float novoPreco = sc.nextFloat();
                        System.out.print("Nova quantidade (" + prodAtualizar.getQuantidade() + "): ");
                        int novaQtd = sc.nextInt();
                        sc.nextLine();

                        prodAtualizar.setNome(novoNome);
                        prodAtualizar.setPreco(novoPreco);
                        prodAtualizar.setQuantidade(novaQtd);

                        dao.atualizarProduto(prodAtualizar);
                        System.out.println("Produto atualizado com sucesso!");
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    break;

                case 4: // Excluir
                    System.out.print("Número do produto a excluir: ");
                    int numExcluir = sc.nextInt();
                    sc.nextLine();
                    dao.excluirProduto(numExcluir);
                    System.out.println("Produto excluído com sucesso!");
                    break;

                case 5: // Sair
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while(opcao != 5);

        dao.close();
        sc.close();
    }
}
