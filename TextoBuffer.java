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

    public ArrayList<String> buscarLinhas(String termo) {
        // Guarda no formato "numero: texto" as linhas que tem o termo procurado
        ArrayList<String> encontrados = new ArrayList<>();
        String termoMinusculo = termo.toLowerCase();

        for (int i = 0; i < linhas.size(); i++) {
            String linhaAtual = linhas.get(i);
            // Compara tudo em minusculo para nao errar por causa de letra maiuscula
            if (linhaAtual.toLowerCase().contains(termoMinusculo)) {
                int numeroLinha = i + 1;
                encontrados.add(numeroLinha + ": " + linhaAtual);
            }
        }

        return encontrados;
    }
}