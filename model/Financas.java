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
