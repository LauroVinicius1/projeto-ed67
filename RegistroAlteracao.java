// Guarda os dados minimos de uma alteracao para conseguir desfazer depois
public class RegistroAlteracao {
    // Tipos simples de acao: "ADICIONAR", "INSERIR", "EDITAR", "REMOVER"
    public String tipo;
    public int numeroLinha;
    public String textoAnterior;

    public RegistroAlteracao(String tipo, int numeroLinha, String textoAnterior) {
        this.tipo = tipo;
        this.numeroLinha = numeroLinha;
        this.textoAnterior = textoAnterior;
    }
}