package br.ufpa.ed.modelo;

import br.ufpa.ed.estruturas.ListaSimples;

// Representa a troca do texto de uma linha que ja existia
public class AcaoEditar extends AcaoEdicao {
    private String textoAnterior;
    private String textoNovo;

    public AcaoEditar(int numeroLinha, String textoAnterior, String textoNovo) {
        super(numeroLinha);
        this.textoAnterior = textoAnterior;
        this.textoNovo = textoNovo;
    }

    @Override
    public String desfazer(ListaSimples<String> linhas) {
        linhas.trocar(numeroLinha - 1, textoAnterior);
        return "Desfez a edicao da linha " + numeroLinha + ".";
    }

    @Override
    public String refazer(ListaSimples<String> linhas) {
        linhas.trocar(numeroLinha - 1, textoNovo);
        return "Refez a edicao da linha " + numeroLinha + ".";
    }
}
