package model;

public class Transacao {
    private static int geradorId = 1;
    private int id;
    private String descricao;
    private double valor;
    private String tipo; // RECEITA ou DESPESA
    private Categoria categoria;
