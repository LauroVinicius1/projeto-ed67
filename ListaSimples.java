import java.util.ArrayList;

// Uma lista bem simples feita por mim para guardar as linhas do texto
public class ListaSimples {
    private ArrayList<String> itens;

    public ListaSimples() {
        this.itens = new ArrayList<>();
    }

    public boolean estaVazia() {
        return itens.isEmpty();
    }

    public int tamanho() {
        return itens.size();
    }

    public void adicionar(String item) {
        // Coloca no final da lista
        itens.add(item);
    }

    public void inserirEm(int indice, String item) {
        // Coloca numa posicao especifica e empurra o resto para frente
        itens.add(indice, item);
    }

    public String pegar(int indice) {
        return itens.get(indice);
    }

    public void trocar(int indice, String novoItem) {
        // Substitui o valor que estava nessa posicao
        itens.set(indice, novoItem);
    }

    public String removerEm(int indice) {
        // Tira o item e deixa os de baixo subirem
        return itens.remove(indice);
    }

    public void limpar() {
        itens.clear();
    }
}