package br.ufpa.ed.estruturas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FilaSimplesTest {

    private FilaSimples<String> fila;

    @BeforeEach
    void setUp() {
        fila = new FilaSimples<>();
    }

    @Test
    void deveIniciarVazia() {
        assertTrue(fila.estaVazia());
        assertEquals(0, fila.tamanho());
    }

    @Test
    void deveSeguirOrdemFIFOAoEnfileirarEDesenfileirar() {
        fila.enfileirar("Tarefa 1");
        fila.enfileirar("Tarefa 2");
        fila.enfileirar("Tarefa 3");

        assertEquals(3, fila.tamanho());
        assertEquals("Tarefa 1", fila.desenfileirar());
        assertEquals("Tarefa 2", fila.desenfileirar());
        assertEquals("Tarefa 3", fila.desenfileirar());
        assertTrue(fila.estaVazia());
    }

    @Test
    void deveConsultarPrimeiroSemRemover() {
        fila.enfileirar("Primeiro");
        fila.enfileirar("Segundo");

        assertEquals("Primeiro", fila.verPrimeiro());
        assertEquals(2, fila.tamanho());
    }

    @Test
    void deveManterIntegridadeAoEsvaziarEEnfileirarNovamente() {
        // Testa borda de zerar ponteiros inicio e fim
        fila.enfileirar("Unico");
        assertEquals("Unico", fila.desenfileirar());
        assertTrue(fila.estaVazia());

        fila.enfileirar("Novo Primeiro");
        fila.enfileirar("Novo Segundo");
        assertEquals("Novo Primeiro", fila.verPrimeiro());
        assertEquals(2, fila.tamanho());
    }

    @Test
    void deveLancarExcecaoAoDesenfileirarFilaVazia() {
        assertThrows(EstruturaVaziaException.class, () -> fila.desenfileirar());
    }

    @Test
    void deveLancarExcecaoAoVerPrimeiroDeFilaVazia() {
        assertThrows(EstruturaVaziaException.class, () -> fila.verPrimeiro());
    }
}

