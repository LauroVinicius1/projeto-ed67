package br.ufpa.ed.modelo;

import br.ufpa.ed.estruturas.ListaSimples;

// Representa quando uma linha nova foi adicionada no final do texto
public class AcaoAdicionar extends AcaoEdicao {
    private String texto;

    public AcaoAdicionar(int numeroLinha, String texto) {
        super(numeroLinha);
        this.texto = texto;
    }

    @Override
    public String desfazer(ListaSimples<String> linhas) {
        linhas.removerEm(numeroLinha - 1);
        return "Desfez a adicao da linha " + numeroLinha + ".";
    }

    @Override
    public String refazer(ListaSimples<String> linhas) {
        linhas.adicionar(texto);
        return "Refez a adicao da linha " + numeroLinha + ".";
    }
}
