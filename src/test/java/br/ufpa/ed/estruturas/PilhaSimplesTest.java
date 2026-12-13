package br.ufpa.ed.estruturas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PilhaSimplesTest {

    private PilhaSimples<String> pilha;

    @BeforeEach
    void setUp() {
        pilha = new PilhaSimples<>();
    }

    @Test
    void deveIniciarVazia() {
        assertTrue(pilha.estaVazia());
        assertEquals(0, pilha.tamanho());
    }

    @Test
    void deveSeguirOrdemLIFOAoEmpilharEDesempilhar() {
        pilha.empilhar("Primeiro");
        pilha.empilhar("Segundo");
        pilha.empilhar("Terceiro");

        assertEquals(3, pilha.tamanho());
        assertEquals("Terceiro", pilha.desempilhar());
        assertEquals("Segundo", pilha.desempilhar());
        assertEquals("Primeiro", pilha.desempilhar());
        assertTrue(pilha.estaVazia());
    }

    @Test
    void deveConsultarTopoSemRemover() {
        pilha.empilhar("Base");
        pilha.empilhar("Topo");

        assertEquals("Topo", pilha.verTopo());
        assertEquals(2, pilha.tamanho());
    }

    @Test
    void deveLancarExcecaoAoDesempilharPilhaVazia() {
        assertThrows(EstruturaVaziaException.class, () -> pilha.desempilhar());
    }

    @Test
    void deveLancarExcecaoAoVerTopoDePilhaVazia() {
        assertThrows(EstruturaVaziaException.class, () -> pilha.verTopo());
    }

    @Test
    void deveLimparPilhaCompletamente() {
        pilha.empilhar("A");
        pilha.empilhar("B");
        pilha.limpar();

        assertTrue(pilha.estaVazia());
        assertEquals(0, pilha.tamanho());
        assertThrows(EstruturaVaziaException.class, () -> pilha.verTopo());
    }
}

