package br.ufpa.ed.modelo;

import br.ufpa.ed.estruturas.ListaSimples;

// Representa quando uma linha foi inserida numa posicao escolhida
public class AcaoInserir extends AcaoEdicao {
    private String texto;

    public AcaoInserir(int numeroLinha, String texto) {
        super(numeroLinha);
        this.texto = texto;
    }

    @Override
    public String desfazer(ListaSimples<String> linhas) {
        linhas.removerEm(numeroLinha - 1);
        return "Desfez a insercao da linha " + numeroLinha + ".";
    }

    @Override
    public String refazer(ListaSimples<String> linhas) {
        linhas.inserirEm(numeroLinha - 1, texto);
        return "Refez a insercao da linha " + numeroLinha + ".";
    }
}
