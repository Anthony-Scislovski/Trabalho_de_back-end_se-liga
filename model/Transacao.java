package model;

public class Transacao {
    private static int geradorId = 1;
    private int id;
    private String descricao;
    private double valor;
    private String tipo; // RECEITA ou DESPESA
    private Categoria categoria;

     // Construtor
    public Transacao(String descricao, double valor, String tipo, Categoria categoria) {
        this.id = geradorId++;
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
        this.categoria = categoria;
    }


    // Getters e Setters (gerados pela IDE)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

  public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }


    // Imprime na tela formatado
    @Override
    public String toString() {
        return "ID " + id + " | " + descricao + " | R$ " + valor + " | " + tipo + " | Categoria: " + categoria;
    }
}
