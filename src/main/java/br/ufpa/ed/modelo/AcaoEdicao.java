package br.ufpa.ed.modelo;

import br.ufpa.ed.estruturas.ListaSimples;

// Classe abstrata que representa qualquer mudanca feita no texto para desfazer/refazer
public abstract class AcaoEdicao {
    protected int numeroLinha;

    public AcaoEdicao(int numeroLinha) {
        this.numeroLinha = numeroLinha;
    }

    public abstract String desfazer(ListaSimples<String> linhas);

    public abstract String refazer(ListaSimples<String> linhas);
}
