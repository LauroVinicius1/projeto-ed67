import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Guarda as linhas de texto que vamos escrevendo enquanto o programa roda
        ArrayList<String> linhas = new ArrayList<>();

        // Le o que a pessoa digita no terminal
        Scanner leitor = new Scanner(System.in);

        // Variavel de controle para saber se o programa continua rodando
        boolean rodando = true;

        System.out.println("=== Editor de Texto Simples (0.1v) ===");

        while (rodando) {
            System.out.println("\nEscolha uma opcao:");
            System.out.println("1 - Escrever uma linha no final");
            System.out.println("2 - Mostrar o texto");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");

            String opcao = leitor.nextLine();

            if (opcao.equals("1")) {
                System.out.print("Digite a linha: ");
                String novaLinha = leitor.nextLine();

                // Coloca a linha nova no final da lista
                linhas.add(novaLinha);
                System.out.println("Linha adicionada.");
            } else if (opcao.equals("2")) {
                System.out.println("\n--- Texto atual ---");

                // Se nao tiver nada escrito ainda, avisa de um jeito simples
                if (linhas.isEmpty()) {
                    System.out.println("(nenhuma linha escrita ainda)");
                } else {
                    // Mostra cada linha na ordem em que foi digitada
                    for (int i = 0; i < linhas.size(); i++) {
                        System.out.println(linhas.get(i));
                    }
                }
            } else if (opcao.equals("0")) {
                // Encerra o laco principal para sair do programa
                rodando = false;
                System.out.println("Saindo do editor...");
            } else {
                System.out.println("Opcao invalida, tente de novo.");
            }
        }

        // Fecha o scanner no final para nao deixar recurso aberto
        leitor.close();
    }
}