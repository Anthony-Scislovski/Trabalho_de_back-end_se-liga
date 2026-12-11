package controller;

import model.Categoria;
import model.Transacao;

public class FinancasController {
    private List<Transacao> listaTransacoes;

    public FinancasController() {
        listaTransacoes = new ArrayList<>();
        // chama a carga inicial exigida na atividade
        carregarDadosIniciais();
    }

private void carregarDadosIniciais() {
        listaTransacoes.add(new Transacao("Salario estagio", 1200.0, "RECEITA", Categoria.SALARIO));
        listaTransacoes.add(new Transacao("Mercado", 300.0, "DESPESA", Categoria.ALIMENTACAO));
        listaTransacoes.add(new Transacao("Onibus", 45.0, "DESPESA", Categoria.TRANSPORTE));
        listaTransacoes.add(new Transacao("Lanche final de semana", 60.0, "DESPESA", Categoria.LAZER));
        listaTransacoes.add(new Transacao("Internet", 100.0, "DESPESA", Categoria.OUTROS));
    }

    
 public void salvar(Transacao t) {
        listaTransacoes.add(t);
    }

    public List<Transacao> getLista() {
        return listaTransacoes;
    }

 public void relatorioPorCategoria() {
        System.out.println("\n--- RELATORIO DE GASTOS ---");
        
        double totalAlimentacao = 0;
        double totalTransporte = 0;
        double totalLazer = 0;
        double totalOutros = 0;

        for (Transacao t : listaTransacoes) {
            if (t.getTipo().equals("DESPESA")) {
                if (t.getCategoria() == Categoria.ALIMENTACAO) {
                    totalAlimentacao = totalAlimentacao + t.getValor();
                } else if (t.getCategoria() == Categoria.TRANSPORTE) {
                    totalTransporte = totalTransporte + t.getValor();
                } else if (t.getCategoria() == Categoria.LAZER) {
                    totalLazer = totalLazer + t.getValor();
                } else if (t.getCategoria() == Categoria.OUTROS) {
                    totalOutros = totalOutros + t.getValor();
                }
            }
        }

    
   System.out.println("Alimentacao: R$ " + totalAlimentacao);
        System.out.println("Transporte: R$ " + totalTransporte);
        System.out.println("Lazer: R$ " + totalLazer);
        System.out.println("Outros: R$ " + totalOutros);
    }
}
