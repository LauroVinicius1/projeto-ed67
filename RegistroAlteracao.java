// Guarda os dados de uma mudanca no texto para poder desfazer ou refazer depois
public class RegistroAlteracao {
    // Tipos usados: "ADICIONAR", "INSERIR", "EDITAR", "REMOVER"
    public String tipo;
    public int numeroLinha;
    public String textoAnterior;
    public String textoNovo;

    public RegistroAlteracao(String tipo, int numeroLinha, String textoAnterior, String textoNovo) {
        this.tipo = tipo;
        this.numeroLinha = numeroLinha;
        this.textoAnterior = textoAnterior;
        this.textoNovo = textoNovo;
    }
}