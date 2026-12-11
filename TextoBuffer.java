import java.util.ArrayList;

// Classe simples so para cuidar da lista de linhas e das operacoes basicas de texto
public class TextoBuffer {
    private ArrayList<String> linhas;

    public TextoBuffer() {
        this.linhas = new ArrayList<>();
    }

    public boolean estaVazio() {
        return linhas.isEmpty();
    }

    public int totalLinhas() {
        return linhas.size();
    }

    public void adicionarNoFinal(String linha) {
        // Coloca a linha nova no fim do texto
        linhas.add(linha);
    }

    public void inserirNaPosicao(int numeroLinha, String linha) {
        // Converte de numero de linha (comeca em 1) para indice da lista (comeca em 0)
        // Permite inserir no final tambem usando totalLinhas() + 1
        int indice = numeroLinha - 1;
        linhas.add(indice, linha);
    }

    public String obterLinha(int numeroLinha) {
        return linhas.get(numeroLinha - 1);
    }

    public void editarLinha(int numeroLinha, String novoTexto) {
        // Troca o texto da linha escolhida pelo novo conteudo
        linhas.set(numeroLinha - 1, novoTexto);
    }

    public String removerLinha(int numeroLinha) {
        // Remove a linha escolhida e deixa as de baixo subirem automaticamente
        return linhas.remove(numeroLinha - 1);
    }
}