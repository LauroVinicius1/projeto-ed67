package br.ufpa.ed.servico;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class EditorTextoTest {

    @Test
    void deveExecutarDesfazerERefazerEdicoesCorretamente() {
        EditorTexto editor = new EditorTexto();
        editor.adicionarLinha("Linha 1");
        editor.editarLinha(1, "Linha 1 editada");
        assertEquals("Linha 1 editada", editor.obterLinha(1));

        assertTrue(editor.desfazer());
        assertEquals("Linha 1", editor.obterLinha(1));

        assertTrue(editor.refazer());
        assertEquals("Linha 1 editada", editor.obterLinha(1));
    }

    @Test
    void deveCarregarArquivoCsvCorretamente() throws IOException {
        EditorTexto editor = new EditorTexto();
        Path tempCsv = Files.createTempFile("exemplo_teste", ".csv");
        Files.write(tempCsv, ("id,titulo,conteudo\n1,Nota,Conteudo CSV\n").getBytes(StandardCharsets.UTF_8));

        int carregadas = editor.carregarArquivo(tempCsv);
        assertEquals(1, carregadas);
        assertEquals("[1] Nota: Conteudo CSV", editor.obterLinha(1));
    }

    @Test
    void deveEnfileirarEProcessarComandosEmOrdemFifo() {
        EditorTexto editor = new EditorTexto();
        editor.enfileirarComando("salvar");
        editor.enfileirarComando("formatar");
        assertEquals(2, editor.comandosPendentes());

        assertEquals("salvar", editor.processarProximoComando());
        assertEquals("[CMD] salvar", editor.obterLinha(1));
        assertEquals(1, editor.comandosPendentes());
    }
}
