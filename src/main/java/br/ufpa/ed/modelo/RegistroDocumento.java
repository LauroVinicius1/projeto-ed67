package br.ufpa.ed.modelo;

public class RegistroDocumento {
    private final String id;
    private final String titulo;
    private final String conteudo;

    public RegistroDocumento(String id, String titulo, String conteudo) {
        this.id = id;
        this.titulo = titulo;
        this.conteudo = conteudo;
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public String formatarLinha() {
        return "[" + id + "] " + titulo + ": " + conteudo;
    }
}
