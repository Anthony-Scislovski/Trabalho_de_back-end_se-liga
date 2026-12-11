package view;

import controller.FinancasController;
import model.Categoria;
import model.Transacao;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        FinancasController controller = new FinancasController();
        int opcao = 0;

    
        while (opcao != 4) {
            System.out.println("\n--- MENU FINANCAS ---");
            System.out.println("1 - Nova Transacao");
            System.out.println("2 - Mostrar Tudo");
            System.out.println("3 - Relatorio de Categorias");
            System.out.println("4 - Sair");
            System.out.print("Digite a opcao: ");
            

            try {
                opcao = Integer.parseInt(leitor.nextLine()); 

                if (opcao == 1) {
                    cadastrar(leitor, controller);
                } else if (opcao == 2) {
                    System.out.println("\n--- MINHAS TRANSACOES ---");
                    for (Transacao t : controller.getLista()) {
                        System.out.println(t.toString());
                    }
                } else if (opcao == 3) {
                    controller.relatorioPorCategoria();
                } else if (opcao == 4) {
                    System.out.println("Saindo do programa...");
                } else {
                    System.out.println("Opcao invalida!");
                }
            } catch (Exception e) {
                // Trata o erro se o usuario digitar letra no lugar do numero
                System.out.println("Erro: Voce digitou uma letra, tente novamente.");
            }
        }
        
        leitor.close();
    }
