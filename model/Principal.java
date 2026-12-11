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
