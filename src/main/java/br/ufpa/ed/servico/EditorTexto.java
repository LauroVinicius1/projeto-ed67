package br.ufpa.ed.servico;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import br.ufpa.ed.estruturas.EstruturaVaziaException;
import br.ufpa.ed.estruturas.FilaSimples;
import br.ufpa.ed.estruturas.ListaSimples;
import br.ufpa.ed.estruturas.PilhaSimples;
import br.ufpa.ed.modelo.AcaoAdicionar;
import br.ufpa.ed.modelo.AcaoEdicao;
import br.ufpa.ed.modelo.AcaoEditar;
import br.ufpa.ed.modelo.AcaoInserir;
import br.ufpa.ed.modelo.AcaoRemover;

// Junta a lista de linhas, as pilhas de historico e a fila de linhas pendentes
public class EditorTexto {
    private ListaSimples<String> linhas;
    private PilhaSimples<AcaoEdicao> pilhaDesfazer;
    private PilhaSimples<AcaoEdicao> pilhaRefazer;
    private FilaSimples<String> filaLinhasPendentes;

    public EditorTexto() {
        this.linhas = new ListaSimples<>();
        this.pilhaDesfazer = new PilhaSimples<>();
        this.pilhaRefazer = new PilhaSimples<>();
        this.filaLinhasPendentes = new FilaSimples<>();
    }

    public boolean estaVazio() {
        return linhas.estaVazia();
    }

    public int totalLinhas() {
        return linhas.tamanho();
    }

    public boolean temFilaPendente() {
        return !filaLinhasPendentes.estaVazia();
    }

    public int tamanhoFila() {
        return filaLinhasPendentes.tamanho();
    }

    public void enfileirarLinha(String linha) {
        filaLinhasPendentes.enfileirar(linha);
    }

    public String processarProximaDaFila() {
        try {
            // Tira a primeira linha da fila; se estiver vazia, cai no catch da excecao propria
            String proxima = filaLinhasPendentes.desenfileirar();
            adicionarLinha(proxima);
            return "Adicionou da fila: \"" + proxima + "\"";
        } catch (EstruturaVaziaException e) {
            return "A fila esta vazia, nao tem nenhuma linha pendente.";
        }
    }

    public int processarTodaAFila() {
        int adicionadas = 0;
        while (!filaLinhasPendentes.estaVazia()) {
            String linha = filaLinhasPendentes.desenfileirar();
            adicionarLinha(linha);
            adicionadas++;
        }
        return adicionadas;
    }

    public String obterLinha(int numeroLinha) {
        return linhas.pegar(numeroLinha - 1);
    }

    public void adicionarLinha(String linha) {
        linhas.adicionar(linha);
        int linhaCriada = linhas.tamanho();

        pilhaDesfazer.empilhar(new AcaoAdicionar(linhaCriada, linha));
        pilhaRefazer.limpar();
    }

    public void inserirLinha(int numeroLinha, String linha) {
        int indice = numeroLinha - 1;
        linhas.inserirEm(indice, linha);

        pilhaDesfazer.empilhar(new AcaoInserir(numeroLinha, linha));
        pilhaRefazer.limpar();
    }

    public void editarLinha(int numeroLinha, String novoTexto) {
        int indice = numeroLinha - 1;
        String textoAntigo = linhas.pegar(indice);

        pilhaDesfazer.empilhar(new AcaoEditar(numeroLinha, textoAntigo, novoTexto));
        linhas.trocar(indice, novoTexto);
        pilhaRefazer.limpar();
    }

    public String removerLinha(int numeroLinha) {
        int indice = numeroLinha - 1;
        String removida = linhas.removerEm(indice);

        pilhaDesfazer.empilhar(new AcaoRemover(numeroLinha, removida));
        pilhaRefazer.limpar();
        return removida;
    }

    // Usa o iterator() da ListaSimples para percorrer todas as linhas em O(n)
    public ListaSimples<String> buscar(String termo) {
        ListaSimples<String> achados = new ListaSimples<>();
        String termoMinusculo = termo.toLowerCase();

        int num = 1;
        for (String texto : linhas) {
            if (texto.toLowerCase().contains(termoMinusculo)) {
                achados.adicionar(num + ": " + texto);
            }
            num++;
        }

        return achados;
    }

    public String desfazer() {
        try {
            AcaoEdicao acao = pilhaDesfazer.desempilhar();
            String msg = acao.desfazer(linhas);
            pilhaRefazer.empilhar(acao);
            return msg;
        } catch (EstruturaVaziaException e) {
            return "Nao tem nenhuma alteracao para desfazer.";
        }
    }

    public String refazer() {
        try {
            AcaoEdicao acao = pilhaRefazer.desempilhar();
            String msg = acao.refazer(linhas);
            pilhaDesfazer.empilhar(acao);
            return msg;
        } catch (EstruturaVaziaException e) {
            return "Nao tem nenhuma alteracao para refazer.";
        }
    }

    // Usa o iterator() para gravar cada linha em O(1) por passo -> O(n) total
    public void salvarEmArquivo(String caminhoArquivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            for (String texto : linhas) {
                bw.write(texto);
                bw.newLine();
            }
        }
    }

    public int carregarDeArquivo(String caminhoArquivo) throws IOException {
        ListaSimples<String> lidas = new ListaSimples<>();
        boolean ehCsv = caminhoArquivo.toLowerCase().endsWith(".csv");

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (ehCsv) {
                    String sep = linha.contains(";") ? ";" : ",";
                    String[] colunas = linha.split(sep);
                    String montada = "";
                    for (int i = 0; i < colunas.length; i++) {
                        montada += colunas[i].trim();
                        if (i < colunas.length - 1) {
                            montada += " | ";
                        }
                    }
                    lidas.adicionar(montada);
                } else {
                    lidas.adicionar(linha);
                }
            }
        }

        linhas.limpar();
        // Percorre a lista temporaria com iterator() em O(n)
        for (String linhaLida : lidas) {
            linhas.adicionar(linhaLida);
        }
        pilhaDesfazer.limpar();
        pilhaRefazer.limpar();
        filaLinhasPendentes.limpar();

        return linhas.tamanho();
    }
}

