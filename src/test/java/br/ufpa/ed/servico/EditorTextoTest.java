package br.ufpa.ed.servico;

import br.ufpa.ed.estruturas.ListaSimples;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class EditorTextoTest {

    private EditorTexto editor;

    @BeforeEach
    void setUp() {
        editor = new EditorTexto();
    }

    @Test
    void deveAdicionarInserirEditarERemoverLinhas() {
        editor.adicionarLinha("Linha 1");
        editor.adicionarLinha("Linha 3");
        editor.inserirLinha(2, "Linha 2");
        editor.editarLinha(1, "Linha 1 Editada");

        assertEquals(3, editor.totalLinhas());
        assertEquals("Linha 1 Editada", editor.obterLinha(1));
        assertEquals("Linha 2", editor.obterLinha(2));

        String removida = editor.removerLinha(2);
        assertEquals("Linha 2", removida);
        assertEquals(2, editor.totalLinhas());
        assertEquals("Linha 3", editor.obterLinha(2));
    }

    @Test
    void deveDesfazerERefazerOperacoesEmCadeia() {
        editor.adicionarLinha("Primeira");
        editor.adicionarLinha("Segunda");
        editor.editarLinha(2, "Segunda Alterada");

        // Desfaz edicao
        editor.desfazer();
        assertEquals("Segunda", editor.obterLinha(2));

        // Desfaz adicao da segunda linha
        editor.desfazer();
        assertEquals(1, editor.totalLinhas());

        // Refaz adicao
        editor.refazer();
        assertEquals(2, editor.totalLinhas());
        assertEquals("Segunda", editor.obterLinha(2));

        // Nova acao deve limpar pilha de refazer
        editor.adicionarLinha("Terceira");
        assertEquals("Nao tem nenhuma alteracao para refazer.", editor.refazer());
    }

    @Test
    void deveProcessarFilaDeLinhasEmLoteNaOrdemFIFO() {
        editor.enfileirarLinha("Lote A");
        editor.enfileirarLinha("Lote B");
        editor.enfileirarLinha("Lote C");

        assertEquals(3, editor.tamanhoFila());

        editor.processarProximaDaFila();
        assertEquals(1, editor.totalLinhas());
        assertEquals("Lote A", editor.obterLinha(1));
        assertEquals(2, editor.tamanhoFila());

        int processadas = editor.processarTodaAFila();
        assertEquals(2, processadas);
        assertEquals(3, editor.totalLinhas());
        assertEquals("Lote B", editor.obterLinha(2));
        assertEquals("Lote C", editor.obterLinha(3));
        assertFalse(editor.temFilaPendente());
    }

    @Test
    void deveBuscarTermoIgnorandoMaiusculasEMinusculas() {
        editor.adicionarLinha("Estruturas de Dados em Java");
        editor.adicionarLinha("Testes unitarios com JUnit");
        editor.adicionarLinha("Universidade Federal do Para");

        ListaSimples<String> resultados = editor.buscar("java");
        assertEquals(1, resultados.tamanho());
        assertEquals("1: Estruturas de Dados em Java", resultados.pegar(0));
    }

    @Test
    void deveSalvarECarregarArquivoCsv(@TempDir Path tempDir) throws IOException {
        Path arquivoCsv = tempDir.resolve("teste.csv");
        Files.writeString(arquivoCsv, "id;titulo;status\n1;Implementar Pilha;Concluido\n");

        int linhasCarregadas = editor.carregarDeArquivo(arquivoCsv.toString());

        assertEquals(2, linhasCarregadas);
        assertEquals("id | titulo | status", editor.obterLinha(1));
        assertEquals("1 | Implementar Pilha | Concluido", editor.obterLinha(2));
    }
}

