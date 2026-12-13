package br.ufpa.ed.estruturas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ListaSimplesTest {

    @Test
    void deveAdicionarEObterElementosNaOrdem() {
        ListaSimples<String> lista = new ListaSimples<>();
        lista.adicionar("A");
        lista.adicionar("B");
        assertEquals(2, lista.tamanho());
        assertEquals("A", lista.obter(0));
        assertEquals("B", lista.obter(1));
    }

    @Test
    void deveInserirElementoNoInicioMeioEFim() {
        ListaSimples<String> lista = new ListaSimples<>();
        lista.adicionar("B");
        lista.inserirEm(0, "A");
        lista.inserirEm(2, "C");
        assertEquals(3, lista.tamanho());
        assertEquals("A", lista.obter(0));
        assertEquals("B", lista.obter(1));
        assertEquals("C", lista.obter(2));
    }

    @Test
    void deveAtualizarElementoComDefinir() {
        ListaSimples<String> lista = new ListaSimples<>();
        lista.adicionar("Antigo");
        lista.definir(0, "Atualizado");
        assertEquals("Atualizado", lista.obter(0));
    }

    @Test
    void deveRemoverElementoEDeslocarSubsequentes() {
        ListaSimples<String> lista = new ListaSimples<>();
        lista.adicionar("X");
        lista.adicionar("Y");
        lista.adicionar("Z");
        String removida = lista.removerEm(1);
        assertEquals("Y", removida);
        assertEquals(2, lista.tamanho());
        assertEquals("Z", lista.obter(1));
    }

    @Test
    void deveLancarExcecaoAoObterOuRemoverEmListaVazia() {
        ListaSimples<String> lista = new ListaSimples<>();
        assertTrue(lista.estaVazia());
        assertThrows(EstruturaVaziaException.class, () -> lista.obter(0));
        assertThrows(EstruturaVaziaException.class, () -> lista.removerEm(0));
    }
}
