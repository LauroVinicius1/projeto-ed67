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

        System.out.println("=== Editor de Texto Simples (0.35v) ===");

        while (rodando) {
            System.out.println("\nEscolha uma opcao:");
            System.out.println("1 - Escrever uma linha no final");
            System.out.println("2 - Mostrar o texto");
            System.out.println("3 - Mostrar linhas numeradas");
            System.out.println("4 - Editar uma linha");
            System.out.println("5 - Remover uma linha");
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
            } else if (opcao.equals("3")) {
                System.out.println("\n--- Linhas numeradas ---");

                if (linhas.isEmpty()) {
                    System.out.println("(nenhuma linha escrita ainda)");
                } else {
                    // Comeca a numeracao em 1 para ficar mais natural para quem esta lendo
                    for (int i = 0; i < linhas.size(); i++) {
                        int numeroLinha = i + 1;
                        System.out.println(numeroLinha + ": " + linhas.get(i));
                    }
                }
            } else if (opcao.equals("4")) {
                // Nao da para editar nada se a lista estiver vazia
                if (linhas.isEmpty()) {
                    System.out.println("Nao ha linhas para editar ainda.");
                } else {
                    System.out.print("Qual o numero da linha que voce quer editar (1 a " + linhas.size() + ")? ");
                    String entradaNumero = leitor.nextLine();

                    try {
                        int numeroLinha = Integer.parseInt(entradaNumero);

                        // Confere se o numero existe na lista (lembrando que na tela comeca em 1)
                        if (numeroLinha < 1 || numeroLinha > linhas.size()) {
                            System.out.println("Numero fora do intervalo. Digite entre 1 e " + linhas.size() + ".");
                        } else {
                            int indice = numeroLinha - 1;
                            System.out.println("Texto atual da linha " + numeroLinha + ": " + linhas.get(indice));
                            System.out.print("Digite o novo texto: ");
                            String novoTexto = leitor.nextLine();

                            // Substitui o conteudo antigo pelo texto novo
                            linhas.set(indice, novoTexto);
                            System.out.println("Linha " + numeroLinha + " atualizada.");
                        }
                    } catch (NumberFormatException e) {
                        // Evita que o programa trave se alguem digitar letras em vez de numero
                        System.out.println("Digite apenas um numero valido.");
                    }
                }
            } else if (opcao.equals("5")) {
                // Nao da para remover nada se nao tiver nenhuma linha
                if (linhas.isEmpty()) {
                    System.out.println("Nao ha linhas para remover ainda.");
                } else {
                    System.out.print("Qual o numero da linha que voce quer remover (1 a " + linhas.size() + ")? ");
                    String entradaNumero = leitor.nextLine();

                    try {
                        int numeroLinha = Integer.parseInt(entradaNumero);

                        // Verifica se o numero esta dentro do que existe na lista
                        if (numeroLinha < 1 || numeroLinha > linhas.size()) {
                            System.out.println("Numero fora do intervalo. Digite entre 1 e " + linhas.size() + ".");
                        } else {
                            int indice = numeroLinha - 1;

                            // Remove a linha; o ArrayList ja puxa as linhas de baixo para cima
                            String linhaRemovida = linhas.remove(indice);
                            System.out.println("Linha " + numeroLinha + " removida: \"" + linhaRemovida + "\"");
                        }
                    } catch (NumberFormatException e) {
                        // Se digitar algo que nao e numero, avisa sem quebrar o loop
                        System.out.println("Digite apenas um numero valido.");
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
