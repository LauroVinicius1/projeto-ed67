package br.ufpa.ed.modelo;

public class AcaoEdicao {
    public enum Tipo {
        ADICIONAR,
        INSERIR,
        EDITAR,
        REMOVER
    }

    private final Tipo tipo;
    private final int indice;
    private final String textoAnterior;
    private final String textoNovo;

    public AcaoEdicao(Tipo tipo, int indice, String textoAnterior, String textoNovo) {
        this.tipo = tipo;
        this.indice = indice;
        this.textoAnterior = textoAnterior;
        this.textoNovo = textoNovo;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public int getIndice() {
        return indice;
    }

    public String getTextoAnterior() {
        return textoAnterior;
    }

    public String getTextoNovo() {
        return textoNovo;
    }
}
