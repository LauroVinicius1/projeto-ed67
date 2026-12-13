package br.ufpa.ed.estruturas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FilaSimplesTest {

    @Test
    void deveEnfileirarEConsultarFrenteSemRemover() {
        FilaSimples<String> fila = new FilaSimples<>();
        fila.enfileirar("cmd1");
        fila.enfileirar("cmd2");
        assertEquals("cmd1", fila.frente());
        assertEquals(2, fila.tamanho());
    }

    @Test
    void deveDesenfileirarSeguindoOrdemFifo() {
        FilaSimples<String> fila = new FilaSimples<>();
        fila.enfileirar("primeiro");
        fila.enfileirar("segundo");
        assertEquals("primeiro", fila.desenfileirar());
        assertEquals("segundo", fila.desenfileirar());
        assertTrue(fila.estaVazia());
    }

    @Test
    void deveLancarExcecaoAoDesenfileirarFilaVazia() {
        FilaSimples<String> fila = new FilaSimples<>();
        assertThrows(EstruturaVaziaException.class, fila::desenfileirar);
    }

    @Test
    void deveLancarExcecaoAoConsultarFrenteDeFilaVazia() {
        FilaSimples<String> fila = new FilaSimples<>();
        assertThrows(EstruturaVaziaException.class, fila::frente);
    }

    @Test
    void deveLimparFilaCorretamente() {
        FilaSimples<String> fila = new FilaSimples<>();
        fila.enfileirar("a");
        fila.enfileirar("b");
        fila.limpar();
        assertTrue(fila.estaVazia());
        assertEquals(0, fila.tamanho());
    }
}
