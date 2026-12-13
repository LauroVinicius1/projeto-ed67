package br.ufpa.ed.estruturas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PilhaSimplesTest {

    @Test
    void deveEmpilharEConsultarTopoSemRemover() {
        PilhaSimples<Integer> pilha = new PilhaSimples<>();
        pilha.empilhar(10);
        pilha.empilhar(20);
        assertEquals(20, pilha.topo());
        assertEquals(2, pilha.tamanho());
    }

    @Test
    void deveDesempilharSeguindoOrdemLifo() {
        PilhaSimples<String> pilha = new PilhaSimples<>();
        pilha.empilhar("primeiro");
        pilha.empilhar("segundo");
        assertEquals("segundo", pilha.desempilhar());
        assertEquals("primeiro", pilha.desempilhar());
        assertTrue(pilha.estaVazia());
    }

    @Test
    void deveLancarExcecaoAoDesempilharPilhaVazia() {
        PilhaSimples<String> pilha = new PilhaSimples<>();
        assertThrows(EstruturaVaziaException.class, pilha::desempilhar);
    }

    @Test
    void deveLancarExcecaoAoConsultarTopoDePilhaVazia() {
        PilhaSimples<String> pilha = new PilhaSimples<>();
        assertThrows(EstruturaVaziaException.class, pilha::topo);
    }

    @Test
    void deveLimparPilhaCorretamente() {
        PilhaSimples<String> pilha = new PilhaSimples<>();
        pilha.empilhar("item");
        pilha.limpar();
        assertTrue(pilha.estaVazia());
        assertEquals(0, pilha.tamanho());
    }
}
