import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

// Cuida das operacoes do editor: linhas, busca, desfazer/refazer e arquivos
public class EditorTexto {
    private ListaSimples linhas;
    private PilhaSimples pilhaDesfazer;
    private PilhaSimples pilhaRefazer;

    public EditorTexto() {
        this.linhas = new ListaSimples();
        this.pilhaDesfazer = new PilhaSimples();
        this.pilhaRefazer = new PilhaSimples();
    }

    public boolean estaVazio() {
        return linhas.estaVazia();
    }

    public int totalLinhas() {
        return linhas.tamanho();
    }

    public boolean podeDesfazer() {
        return !pilhaDesfazer.estaVazia();
    }

    public boolean podeRefazer() {
        return !pilhaRefazer.estaVazia();
    }

    public String obterLinha(int numeroLinha) {
        return linhas.pegar(numeroLinha - 1);
    }

    public void adicionarLinha(String linha) {
        linhas.adicionar(linha);
        int linhaCriada = linhas.tamanho();

        // Registra a acao e limpa o refazer porque comecou um novo rumo de edicao
        pilhaDesfazer.empilhar(new RegistroAlteracao("ADICIONAR", linhaCriada, null, linha));
        pilhaRefazer.limpar();
    }

    public void inserirLinha(int numeroLinha, String linha) {
        int indice = numeroLinha - 1;
        linhas.inserirEm(indice, linha);

        pilhaDesfazer.empilhar(new RegistroAlteracao("INSERIR", numeroLinha, null, linha));
        pilhaRefazer.limpar();
    }

    public void editarLinha(int numeroLinha, String novoTexto) {
        int indice = numeroLinha - 1;
        String textoAntigo = linhas.pegar(indice);

        // Guarda o texto antes e depois para conseguir desfazer e refazer
        pilhaDesfazer.empilhar(new RegistroAlteracao("EDITAR", numeroLinha, textoAntigo, novoTexto));
        linhas.trocar(indice, novoTexto);
        pilhaRefazer.limpar();
    }

    public String removerLinha(int numeroLinha) {
        int indice = numeroLinha - 1;
        String removida = linhas.removerEm(indice);

        pilhaDesfazer.empilhar(new RegistroAlteracao("REMOVER", numeroLinha, removida, null));
        pilhaRefazer.limpar();
        return removida;
    }

    public ArrayList<String> buscar(String termo) {
        ArrayList<String> achados = new ArrayList<>();
        String termoMinusculo = termo.toLowerCase();

        for (int i = 0; i < linhas.tamanho(); i++) {
            String texto = linhas.pegar(i);
            // Deixa tudo em minusculo so na comparacao para achar mesmo com caixa diferente
            if (texto.toLowerCase().contains(termoMinusculo)) {
                int num = i + 1;
                achados.add(num + ": " + texto);
            }
        }

        return achados;
    }

    public String desfazer() {
        RegistroAlteracao reg = pilhaDesfazer.desempilhar();
        if (reg == null) {
            return "Nao tem nenhuma alteracao para desfazer.";
        }

        if (reg.tipo.equals("ADICIONAR") || reg.tipo.equals("INSERIR")) {
            // Desfazer adicao ou insercao tira a linha que tinha entrado
            linhas.removerEm(reg.numeroLinha - 1);
            pilhaRefazer.empilhar(reg);
            return "Desfez a adicao/insercao da linha " + reg.numeroLinha + ".";
        } else if (reg.tipo.equals("EDITAR")) {
            // Volta o texto anterior que tinha sido salvo
            linhas.trocar(reg.numeroLinha - 1, reg.textoAnterior);
            pilhaRefazer.empilhar(reg);
            return "Desfez a edicao da linha " + reg.numeroLinha + ".";
        } else if (reg.tipo.equals("REMOVER")) {
            // Coloca a linha apagada de volta no lugar dela
            linhas.inserirEm(reg.numeroLinha - 1, reg.textoAnterior);
            pilhaRefazer.empilhar(reg);
            return "Desfez a remocao da linha " + reg.numeroLinha + ".";
        }

        return "Nada feito.";
    }

    public String refazer() {
        RegistroAlteracao reg = pilhaRefazer.desempilhar();
        if (reg == null) {
            return "Nao tem nenhuma alteracao para refazer.";
        }

        if (reg.tipo.equals("ADICIONAR")) {
            linhas.adicionar(reg.textoNovo);
            pilhaDesfazer.empilhar(reg);
            return "Refez a adicao da linha " + reg.numeroLinha + ".";
        } else if (reg.tipo.equals("INSERIR")) {
            linhas.inserirEm(reg.numeroLinha - 1, reg.textoNovo);
            pilhaDesfazer.empilhar(reg);
            return "Refez a insercao da linha " + reg.numeroLinha + ".";
        } else if (reg.tipo.equals("EDITAR")) {
            linhas.trocar(reg.numeroLinha - 1, reg.textoNovo);
            pilhaDesfazer.empilhar(reg);
            return "Refez a edicao da linha " + reg.numeroLinha + ".";
        } else if (reg.tipo.equals("REMOVER")) {
            linhas.removerEm(reg.numeroLinha - 1);
            pilhaDesfazer.empilhar(reg);
            return "Refez a remocao da linha " + reg.numeroLinha + ".";
        }

        return "Nada feito.";
    }

    public void salvarEmArquivo(String caminhoArquivo) throws IOException {
        // Grava todas as linhas uma embaixo da outra no arquivo escolhido
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            for (int i = 1; i <= linhas.tamanho(); i++) {
                bw.write(obterLinha(i));
                bw.newLine();
            }
        }
    }

    public int carregarDeArquivo(String caminhoArquivo) throws IOException {
        ArrayList<String> lidas = new ArrayList<>();
        boolean ehCsv = caminhoArquivo.toLowerCase().endsWith(".csv");

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (ehCsv) {
                    // Separa colunas simples por ; ou , e junta com " | " para ficar legivel
                    String sep = linha.contains(";") ? ";" : ",";
                    String[] colunas = linha.split(sep);
                    String montada = "";
                    for (int i = 0; i < colunas.length; i++) {
                        montada += colunas[i].trim();
                        if (i < colunas.length - 1) {
                            montada += " | ";
                        }
                    }
                    lidas.add(montada);
                } else {
                    lidas.add(linha);
                }
            }
        }

        // Troca o conteudo atual pelas linhas carregadas e reseta desfazer/refazer
        linhas.limpar();
        for (int i = 0; i < lidas.size(); i++) {
            linhas.adicionar(lidas.get(i));
        }
        pilhaDesfazer.limpar();
        pilhaRefazer.limpar();

        return linhas.tamanho();
    }
}