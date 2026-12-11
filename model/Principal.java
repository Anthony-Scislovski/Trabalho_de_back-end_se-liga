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
            
