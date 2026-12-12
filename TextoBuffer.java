import java.util.ArrayList;

// Classe simples so para cuidar da lista de linhas, operacoes e historico de desfazer
public class TextoBuffer {
    private ArrayList<String> linhas;
    private ArrayList<RegistroAlteracao> historicoDesfazer;

    public TextoBuffer() {
        this.linhas = new ArrayList<>();
        this.historicoDesfazer = new ArrayList<>();
    }

    public boolean estaVazio() {
        return linhas.isEmpty();
    }

    public int totalLinhas() {
        return linhas.size();
    }

    public boolean podeDesfazer() {
        return !historicoDesfazer.isEmpty();
    }

    public void adicionarNoFinal(String linha) {
        // Coloca a linha nova no fim do texto
        linhas.add(linha);
        int linhaCriada = linhas.size();

        // Anota que essa linha foi adicionada no final para poder remover no desfazer
        historicoDesfazer.add(new RegistroAlteracao("ADICIONAR", linhaCriada, null));
    }

    public void inserirNaPosicao(int numeroLinha, String linha) {
        // Converte de numero de linha (comeca em 1) para indice da lista (comeca em 0)
        int indice = numeroLinha - 1;
        linhas.add(indice, linha);

        // Anota a posicao onde entrou para poder tirar depois se desfizer
        historicoDesfazer.add(new RegistroAlteracao("INSERIR", numeroLinha, null));
    }

    public String obterLinha(int numeroLinha) {
        return linhas.get(numeroLinha - 1);
    }

    public void editarLinha(int numeroLinha, String novoTexto) {
        int indice = numeroLinha - 1;
        String textoAntigo = linhas.get(indice);

        // Salva o texto antigo antes de trocar pelo novo
        historicoDesfazer.add(new RegistroAlteracao("EDITAR", numeroLinha, textoAntigo));
        linhas.set(indice, novoTexto);
    }

    public String removerLinha(int numeroLinha) {
        int indice = numeroLinha - 1;

        // Guarda o texto que estava na linha antes de apagar
        String linhaRemovida = linhas.remove(indice);
        historicoDesfazer.add(new RegistroAlteracao("REMOVER", numeroLinha, linhaRemovida));
        return linhaRemovida;
    }

    public String desfazerUltimaAlteracao() {
        if (historicoDesfazer.isEmpty()) {
            return null;
        }

        // Pega o ultimo registro salvo (o que esta no fim da lista de historico)
        int ultimoIndice = historicoDesfazer.size() - 1;
        RegistroAlteracao ultimo = historicoDesfazer.remove(ultimoIndice);

        if (ultimo.tipo.equals("ADICIONAR") || ultimo.tipo.equals("INSERIR")) {
            // Se adicionou ou inseriu, desfazer significa tirar a linha que entrou
            linhas.remove(ultimo.numeroLinha - 1);
            return "Desfez a adicao/insercao da linha " + ultimo.numeroLinha + ".";
        } else if (ultimo.tipo.equals("EDITAR")) {
            // Se editou, volta o texto antigo que tinha sido guardado
            linhas.set(ultimo.numeroLinha - 1, ultimo.textoAnterior);
            return "Desfez a edicao da linha " + ultimo.numeroLinha + ".";
        } else if (ultimo.tipo.equals("REMOVER")) {
            // Se removeu, coloca a linha apagada de volta no mesmo lugar
            linhas.add(ultimo.numeroLinha - 1, ultimo.textoAnterior);
            return "Desfez a remocao da linha " + ultimo.numeroLinha + ".";
        }

        return "Nada feito.";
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
