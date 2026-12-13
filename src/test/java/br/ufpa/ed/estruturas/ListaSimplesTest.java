package br.ufpa.ed.estruturas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class ListaSimplesTest {

    private ListaSimples<String> lista;

    @BeforeEach
    void setUp() {
        lista = new ListaSimples<>();
    }

    @Test
    void deveAdicionarElementosNoFinalEManterOrdem() {
        for (int i = 0; i < 15; i++) {
            lista.adicionar("Linha " + i);
        }
        assertEquals(15, lista.tamanho());
        assertEquals("Linha 0", lista.pegar(0));
        assertEquals("Linha 14", lista.pegar(14));
    }

    @Test
    void deveInserirNoInicioMeioEFimCorretamente() {
        lista.adicionar("Meio");
        lista.inserirEm(0, "Inicio"); // Borda: inicio
        lista.inserirEm(2, "Fim");    // Borda: fim
        lista.inserirEm(1, "Entre");  // Meio

        assertEquals(4, lista.tamanho());
        assertEquals("Inicio", lista.pegar(0));
        assertEquals("Entre", lista.pegar(1));
        assertEquals("Meio", lista.pegar(2));
        assertEquals("Fim", lista.pegar(3));
    }

    @Test
    void deveTrocarElementoExistente() {
        lista.adicionar("Original");
        lista.trocar(0, "Editado");

        assertEquals("Editado", lista.pegar(0));
        assertEquals(1, lista.tamanho());
    }

    @Test
    void deveRemoverDoInicioMeioEFimEAtualizarPonteiros() {
        lista.adicionar("A");
        lista.adicionar("B");
        lista.adicionar("C");
        lista.adicionar("D");

        assertEquals("B", lista.removerEm(1)); // Remove do meio
        assertEquals("A", lista.removerEm(0)); // Remove do inicio
        assertEquals("D", lista.removerEm(1)); // Remove do fim (atualiza ponteiro fim)
        assertEquals(1, lista.tamanho());
        assertEquals("C", lista.pegar(0));

        // Garante que adicionar apos remover o ultimo elemento ainda funciona corretamente
        lista.adicionar("E");
        assertEquals("E", lista.pegar(1));
    }

    @Test
    void devePercorrerComForEachELancarExcecaoNoFimDoIterador() {
        lista.adicionar("Um");
        lista.adicionar("Dois");
        lista.adicionar("Tres");

        StringBuilder concatenado = new StringBuilder();
        for (String item : lista) {
            concatenado.append(item).append("-");
        }
        assertEquals("Um-Dois-Tres-", concatenado.toString());

        Iterator<String> it = lista.iterator();
        assertTrue(it.hasNext());
        assertEquals("Um", it.next());
        assertEquals("Dois", it.next());
        assertEquals("Tres", it.next());
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    void deveLancarExcecaoAoRemoverDeListaVazia() {
        assertThrows(EstruturaVaziaException.class, () -> lista.removerEm(0));
    }

    @Test
    void deveLancarExcecaoParaIndicesInvalidos() {
        lista.adicionar("Unico");

        assertThrows(IndexOutOfBoundsException.class, () -> lista.pegar(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.pegar(1));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.inserirEm(2, "Invalido"));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.trocar(1, "Invalido"));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.removerEm(1));
    }
}

