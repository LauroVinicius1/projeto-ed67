import java.util.ArrayList;

// Pilha simples (ultimo a entrar e o primeiro a sair) para ajudar no desfazer e refazer
public class PilhaSimples {
    private ArrayList<RegistroAlteracao> elementos;

    public PilhaSimples() {
        this.elementos = new ArrayList<>();
    }

    public boolean estaVazia() {
        return elementos.isEmpty();
    }

    public void empilhar(RegistroAlteracao item) {
        // Coloca no topo da pilha (no final do ArrayList)
        elementos.add(item);
    }

    public RegistroAlteracao desempilhar() {
        if (elementos.isEmpty()) {
            return null;
        }
        // Tira e devolve o ultimo item que foi colocado
        int ultimo = elementos.size() - 1;
        return elementos.remove(ultimo);
    }

    public void limpar() {
        elementos.clear();
    }
}