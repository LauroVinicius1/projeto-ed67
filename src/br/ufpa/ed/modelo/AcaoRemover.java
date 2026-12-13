package br.ufpa.ed.modelo;

import br.ufpa.ed.estruturas.ListaSimples;

// Representa a remocao de uma linha para poder colocar ela de volta se desfizer
public class AcaoRemover extends AcaoEdicao {
    private String textoRemovido;

    public AcaoRemover(int numeroLinha, String textoRemovido) {
        super(numeroLinha);
        this.textoRemovido = textoRemovido;
    }

    @Override
    public String desfazer(ListaSimples<String> linhas) {
        linhas.inserirEm(numeroLinha - 1, textoRemovido);
        return "Desfez a remocao da linha " + numeroLinha + ".";
    }

    @Override
    public String refazer(ListaSimples<String> linhas) {
        linhas.removerEm(numeroLinha - 1);
        return "Refez a remocao da linha " + numeroLinha + ".";
    }
}
