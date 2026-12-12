import java.util.ArrayList;

// Classe simples so para cuidar da lista de linhas, operacoes e historicos de desfazer/refazer
public class TextoBuffer {
    private ArrayList<String> linhas;
    private ArrayList<RegistroAlteracao> historicoDesfazer;
    private ArrayList<RegistroAlteracao> historicoRefazer;

    public TextoBuffer() {
        this.linhas = new ArrayList<>();
        this.historicoDesfazer = new ArrayList<>();
        this.historicoRefazer = new ArrayList<>();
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

    public boolean podeRefazer() {
        return !historicoRefazer.isEmpty();
    }

    public void carregarLinhas(ArrayList<String> novasLinhas) {
        // Substitui o conteudo atual pelas linhas lidas do arquivo e zera os historicos
        linhas.clear();
        for (int i = 0; i < novasLinhas.size(); i++) {
            linhas.add(novasLinhas.get(i));
        }
        historicoDesfazer.clear();
        historicoRefazer.clear();
    }

    public void adicionarNoFinal(String linha) {
        // Coloca a linha nova no fim do texto
        linhas.add(linha);
        int linhaCriada = linhas.size();

        // Guarda o texto que entrou caso precise refazer depois de desfazer
        historicoDesfazer.add(new RegistroAlteracao("ADICIONAR", linhaCriada, null, linha));

        // Se fez uma alteracao nova, o que estava guardado para refazer deixa de fazer sentido
        historicoRefazer.clear();
    }

    public void inserirNaPosicao(int numeroLinha, String linha) {
        // Converte de numero de linha (comeca em 1) para indice da lista (comeca em 0)
        int indice = numeroLinha - 1;
        linhas.add(indice, linha);

        // Guarda a posicao e o texto inserido para desfazer ou refazer depois
        historicoDesfazer.add(new RegistroAlteracao("INSERIR", numeroLinha, null, linha));
        historicoRefazer.clear();
    }

    public String obterLinha(int numeroLinha) {
        return linhas.get(numeroLinha - 1);
    }

    public void editarLinha(int numeroLinha, String novoTexto) {
        int indice = numeroLinha - 1;
        String textoAntigo = linhas.get(indice);

        // Salva o texto antigo e o novo para conseguir ir e voltar nessa edicao
        historicoDesfazer.add(new RegistroAlteracao("EDITAR", numeroLinha, textoAntigo, novoTexto));
        linhas.set(indice, novoTexto);
        historicoRefazer.clear();
    }

    public String removerLinha(int numeroLinha) {
        int indice = numeroLinha - 1;

        // Guarda o texto removido antes de apagar
        String linhaRemovida = linhas.remove(indice);
        historicoDesfazer.add(new RegistroAlteracao("REMOVER", numeroLinha, linhaRemovida, null));
        historicoRefazer.clear();
        return linhaRemovida;
    }

    public String desfazerUltimaAlteracao() {
        if (historicoDesfazer.isEmpty()) {
            return null;
        }

        // Pega o ultimo registro salvo (o que esta no fim da lista)
        int ultimoIndice = historicoDesfazer.size() - 1;
        RegistroAlteracao ultimo = historicoDesfazer.remove(ultimoIndice);

        if (ultimo.tipo.equals("ADICIONAR") || ultimo.tipo.equals("INSERIR")) {
            // Se adicionou ou inseriu, desfazer significa tirar a linha que entrou
            linhas.remove(ultimo.numeroLinha - 1);
            historicoRefazer.add(ultimo);
            return "Desfez a adicao/insercao da linha " + ultimo.numeroLinha + ".";
        } else if (ultimo.tipo.equals("EDITAR")) {
            // Se editou, volta o texto antigo que tinha sido guardado
            linhas.set(ultimo.numeroLinha - 1, ultimo.textoAnterior);
            historicoRefazer.add(ultimo);
            return "Desfez a edicao da linha " + ultimo.numeroLinha + ".";
        } else if (ultimo.tipo.equals("REMOVER")) {
            // Se removeu, coloca a linha apagada de volta no mesmo lugar
            linhas.add(ultimo.numeroLinha - 1, ultimo.textoAnterior);
            historicoRefazer.add(ultimo);
            return "Desfez a remocao da linha " + ultimo.numeroLinha + ".";
        }

        return "Nada feito.";
    }

    public String refazerUltimaAlteracao() {
        if (historicoRefazer.isEmpty()) {
            return null;
        }

        // Pega a ultima acao que foi desfeita para aplicar de novo
        int ultimoIndice = historicoRefazer.size() - 1;
        RegistroAlteracao item = historicoRefazer.remove(ultimoIndice);

        if (item.tipo.equals("ADICIONAR")) {
            linhas.add(item.textoNovo);
            historicoDesfazer.add(item);
            return "Refez a adicao da linha " + item.numeroLinha + ".";
        } else if (item.tipo.equals("INSERIR")) {
            linhas.add(item.numeroLinha - 1, item.textoNovo);
            historicoDesfazer.add(item);
            return "Refez a insercao da linha " + item.numeroLinha + ".";
        } else if (item.tipo.equals("EDITAR")) {
            linhas.set(item.numeroLinha - 1, item.textoNovo);
            historicoDesfazer.add(item);
            return "Refez a edicao da linha " + item.numeroLinha + ".";
        } else if (item.tipo.equals("REMOVER")) {
            linhas.remove(item.numeroLinha - 1);
            historicoDesfazer.add(item);
            return "Refez a remocao da linha " + item.numeroLinha + ".";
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