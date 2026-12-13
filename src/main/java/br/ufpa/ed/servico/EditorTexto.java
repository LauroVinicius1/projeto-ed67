package br.ufpa.ed.servico;

import br.ufpa.ed.estruturas.EstruturaVaziaException;
import br.ufpa.ed.estruturas.FilaSimples;
import br.ufpa.ed.estruturas.ListaSimples;
import br.ufpa.ed.estruturas.PilhaSimples;
import br.ufpa.ed.modelo.AcaoEdicao;
import br.ufpa.ed.modelo.RegistroDocumento;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class EditorTexto {
    private final ListaSimples<String> linhas;
    private final PilhaSimples<AcaoEdicao> pilhaUndo;
    private final PilhaSimples<AcaoEdicao> pilhaRedo;
    private final FilaSimples<String> filaComandos;

    public EditorTexto() {
        this.linhas = new ListaSimples<>();
        this.pilhaUndo = new PilhaSimples<>();
        this.pilhaRedo = new PilhaSimples<>();
        this.filaComandos = new FilaSimples<>();
    }

    public int totalLinhas() {
        return linhas.tamanho();
    }

    public String obterLinha(int numeroLinha) {
        validarNumeroLinha(numeroLinha);
        return linhas.obter(numeroLinha - 1);
    }

    public void adicionarLinha(String texto) {
        int indice = linhas.tamanho();
        linhas.adicionar(texto);
        pilhaUndo.empilhar(new AcaoEdicao(AcaoEdicao.Tipo.ADICIONAR, indice, null, texto));
        pilhaRedo.limpar();
    }

    public void inserirLinha(int numeroLinha, String texto) {
        if (numeroLinha < 1 || numeroLinha > linhas.tamanho() + 1) {
            throw new IndexOutOfBoundsException("Posicao invalida: " + numeroLinha);
        }
        int indice = numeroLinha - 1;
        linhas.inserirEm(indice, texto);
        pilhaUndo.empilhar(new AcaoEdicao(AcaoEdicao.Tipo.INSERIR, indice, null, texto));
        pilhaRedo.limpar();
    }

    public void editarLinha(int numeroLinha, String novoTexto) {
        validarNumeroLinha(numeroLinha);
        int indice = numeroLinha - 1;
        String anterior = linhas.obter(indice);
        linhas.definir(indice, novoTexto);
        pilhaUndo.empilhar(new AcaoEdicao(AcaoEdicao.Tipo.EDITAR, indice, anterior, novoTexto));
        pilhaRedo.limpar();
    }

    public String removerLinha(int numeroLinha) {
        validarNumeroLinha(numeroLinha);
        int indice = numeroLinha - 1;
        String removida = linhas.removerEm(indice);
        pilhaUndo.empilhar(new AcaoEdicao(AcaoEdicao.Tipo.REMOVER, indice, removida, null));
        pilhaRedo.limpar();
        return removida;
    }

    public boolean desfazer() {
        if (pilhaUndo.estaVazia()) {
            return false;
        }
        AcaoEdicao acao = pilhaUndo.desempilhar();
        switch (acao.getTipo()) {
            case ADICIONAR:
            case INSERIR:
                linhas.removerEm(acao.getIndice());
                break;
            case EDITAR:
                linhas.definir(acao.getIndice(), acao.getTextoAnterior());
                break;
            case REMOVER:
                linhas.inserirEm(acao.getIndice(), acao.getTextoAnterior());
                break;
        }
        pilhaRedo.empilhar(acao);
        return true;
    }

    public boolean refazer() {
        if (pilhaRedo.estaVazia()) {
            return false;
        }
        AcaoEdicao acao = pilhaRedo.desempilhar();
        switch (acao.getTipo()) {
            case ADICIONAR:
            case INSERIR:
                linhas.inserirEm(acao.getIndice(), acao.getTextoNovo());
                break;
            case EDITAR:
                linhas.definir(acao.getIndice(), acao.getTextoNovo());
                break;
            case REMOVER:
                linhas.removerEm(acao.getIndice());
                break;
        }
        pilhaUndo.empilhar(acao);
        return true;
    }

    public ListaSimples<String> buscar(String termo) {
        ListaSimples<String> resultados = new ListaSimples<>();
        if (termo == null || termo.isEmpty()) {
            return resultados;
        }
        String alvo = termo.toLowerCase();
        for (int i = 0; i < linhas.tamanho(); i++) {
            String linha = linhas.obter(i);
            if (linha.toLowerCase().contains(alvo)) {
                resultados.adicionar((i + 1) + ": " + linha);
            }
        }
        return resultados;
    }

    public void enfileirarComando(String comando) {
        filaComandos.enfileirar(comando);
    }

    public int comandosPendentes() {
        return filaComandos.tamanho();
    }

    public String processarProximoComando() {
        if (filaComandos.estaVazia()) {
            throw new EstruturaVaziaException("Nao ha comandos pendentes na fila.");
        }
        String cmd = filaComandos.desenfileirar();
        adicionarLinha("[CMD] " + cmd);
        return cmd;
    }

    public void salvarEmArquivo(Path caminho) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(caminho, StandardCharsets.UTF_8)) {
            for (int i = 0; i < linhas.tamanho(); i++) {
                writer.write(linhas.obter(i));
                writer.newLine();
            }
        }
    }

    public int carregarArquivo(Path caminho) throws IOException {
        int carregadas = 0;
        String nomeArquivo = caminho.getFileName().toString().toLowerCase();
        boolean ehCsv = nomeArquivo.endsWith(".csv");

        try (BufferedReader reader = Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {
            String linha;
            boolean primeiraLinha = true;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                if (ehCsv) {
                    String separador = linha.contains(";") ? ";" : ",";
                    String[] partes = linha.split(separador, -1);
                    if (primeiraLinha && partes.length >= 3
                            && partes[0].trim().equalsIgnoreCase("id")
                            && partes[1].trim().equalsIgnoreCase("titulo")) {
                        primeiraLinha = false;
                        continue;
                    }
                    primeiraLinha = false;
                    if (partes.length >= 3) {
                        RegistroDocumento reg = new RegistroDocumento(
                                partes[0].trim(), partes[1].trim(), partes[2].trim());
                        linhas.adicionar(reg.formatarLinha());
                    } else {
                        linhas.adicionar(String.join(" | ", partes));
                    }
                } else {
                    linhas.adicionar(linha);
                }
                carregadas++;
            }
        }
        return carregadas;
    }

    public void carregarDemoCsv(Path caminhoCsv) {
        if (Files.exists(caminhoCsv)) {
            try {
                carregarArquivo(caminhoCsv);
                return;
            } catch (IOException ignored) {
            }
        }
        linhas.adicionar("[1] Introducao: Demo inicial carregada automaticamente na v1.4");
        linhas.adicionar("[2] Estruturas: ListaSimples, PilhaSimples e FilaSimples ativas");
        linhas.adicionar("[3] Testes: JUnit 5 configurado para estruturas e servico");
    }

    private void validarNumeroLinha(int numeroLinha) {
        if (linhas.estaVazia()) {
            throw new EstruturaVaziaException("Nao ha linhas no editor.");
        }
        if (numeroLinha < 1 || numeroLinha > linhas.tamanho()) {
            throw new IndexOutOfBoundsException("Numero de linha invalido: " + numeroLinha);
        }
    }
}
