import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Usa a classe auxiliar para guardar e mexer nas linhas do texto
        TextoBuffer buffer = new TextoBuffer();

        // Le o que a pessoa digita no terminal
        Scanner leitor = new Scanner(System.in);

        // Variavel de controle para saber se o programa continua rodando
        boolean rodando = true;

        System.out.println("=== Editor de Texto Simples (0.9v) ===");

        while (rodando) {
            System.out.println("\nEscolha uma opcao:");
            System.out.println("1 - Escrever uma linha no final");
            System.out.println("2 - Mostrar o texto");
            System.out.println("3 - Mostrar linhas numeradas");
            System.out.println("4 - Editar uma linha");
            System.out.println("5 - Remover uma linha");
            System.out.println("6 - Inserir uma linha em uma posicao");
            System.out.println("7 - Buscar palavra ou frase");
            System.out.println("8 - Desfazer ultima alteracao (undo)");
            System.out.println("9 - Refazer alteracao (redo)");
            System.out.println("10 - Salvar texto em arquivo");
            System.out.println("11 - Carregar texto ou CSV de arquivo");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");

            String opcao = leitor.nextLine();

            if (opcao.equals("1")) {
                System.out.print("Digite a linha: ");
                String novaLinha = leitor.nextLine();

                buffer.adicionarNoFinal(novaLinha);
                System.out.println("Linha adicionada.");
            } else if (opcao.equals("2")) {
                System.out.println("\n--- Texto atual ---");

                // Se nao tiver nada escrito ainda, avisa de um jeito simples
                if (buffer.estaVazio()) {
                    System.out.println("(nenhuma linha escrita ainda)");
                } else {
                    // Mostra cada linha na ordem em que foi digitada
                    for (int i = 1; i <= buffer.totalLinhas(); i++) {
                        System.out.println(buffer.obterLinha(i));
                    }
                }
            } else if (opcao.equals("3")) {
                System.out.println("\n--- Linhas numeradas ---");

                if (buffer.estaVazio()) {
                    System.out.println("(nenhuma linha escrita ainda)");
                } else {
                    // Comeca a numeracao em 1 para ficar mais natural para quem esta lendo
                    for (int i = 1; i <= buffer.totalLinhas(); i++) {
                        System.out.println(i + ": " + buffer.obterLinha(i));
                    }
                }
            } else if (opcao.equals("4")) {
                // Nao da para editar nada se a lista estiver vazia
                if (buffer.estaVazio()) {
                    System.out.println("Nao ha linhas para editar ainda.");
                } else {
                    System.out.print("Qual o numero da linha que voce quer editar (1 a " + buffer.totalLinhas() + ")? ");
                    String entradaNumero = leitor.nextLine();

                    try {
                        int numeroLinha = Integer.parseInt(entradaNumero);

                        // Confere se o numero existe na lista
                        if (numeroLinha < 1 || numeroLinha > buffer.totalLinhas()) {
                            System.out.println("Numero fora do intervalo. Digite entre 1 e " + buffer.totalLinhas() + ".");
                        } else {
                            System.out.println("Texto atual da linha " + numeroLinha + ": " + buffer.obterLinha(numeroLinha));
                            System.out.print("Digite o novo texto: ");
                            String novoTexto = leitor.nextLine();

                            buffer.editarLinha(numeroLinha, novoTexto);
                            System.out.println("Linha " + numeroLinha + " atualizada.");
                        }
                    } catch (NumberFormatException e) {
                        // Evita que o programa trave se alguem digitar letras em vez de numero
                        System.out.println("Digite apenas um numero valido.");
                    }
                }
            } else if (opcao.equals("5")) {
                // Nao da para remover nada se nao tiver nenhuma linha
                if (buffer.estaVazio()) {
                    System.out.println("Nao ha linhas para remover ainda.");
                } else {
                    System.out.print("Qual o numero da linha que voce quer remover (1 a " + buffer.totalLinhas() + ")? ");
                    String entradaNumero = leitor.nextLine();

                    try {
                        int numeroLinha = Integer.parseInt(entradaNumero);

                        // Verifica se o numero esta dentro do que existe na lista
                        if (numeroLinha < 1 || numeroLinha > buffer.totalLinhas()) {
                            System.out.println("Numero fora do intervalo. Digite entre 1 e " + buffer.totalLinhas() + ".");
                        } else {
                            String linhaRemovida = buffer.removerLinha(numeroLinha);
                            System.out.println("Linha " + numeroLinha + " removida: \"" + linhaRemovida + "\"");
                        }
                    } catch (NumberFormatException e) {
                        // Se digitar algo que nao e numero, avisa sem quebrar o loop
                        System.out.println("Digite apenas um numero valido.");
                    }
                }
            } else if (opcao.equals("6")) {
                int maxPosicao = buffer.totalLinhas() + 1;
                System.out.print("Em qual numero de linha voce quer inserir (1 a " + maxPosicao + ")? ");
                String entradaPosicao = leitor.nextLine();

                try {
                    int posicao = Integer.parseInt(entradaPosicao);

                    // Permite inserir de 1 ate totalLinhas() + 1 (se passar disso ou for menor que 1, avisa)
                    if (posicao < 1 || posicao > maxPosicao) {
                        System.out.println("Posicao fora do intervalo. Digite entre 1 e " + maxPosicao + ".");
                    } else {
                        System.out.print("Digite a linha para inserir: ");
                        String novaLinha = leitor.nextLine();

                        buffer.inserirNaPosicao(posicao, novaLinha);
                        System.out.println("Linha inserida na posicao " + posicao + ".");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Digite apenas um numero valido.");
                }
            } else if (opcao.equals("7")) {
                if (buffer.estaVazio()) {
                    System.out.println("Nao ha linhas para buscar ainda.");
                } else {
                    System.out.print("Digite a palavra ou frase para buscar: ");
                    String termo = leitor.nextLine();

                    // Se deixar em branco, avisa para digitar algo
                    if (termo.isEmpty()) {
                        System.out.println("Digite algum texto para fazer a busca.");
                    } else {
                        ArrayList<String> resultados = buffer.buscarLinhas(termo);
                        if (resultados.isEmpty()) {
                            System.out.println("Nenhuma linha encontrada com \"" + termo + "\".");
                        } else {
                            System.out.println("\n--- Resultados da busca ---");
                            for (int i = 0; i < resultados.size(); i++) {
                                System.out.println(resultados.get(i));
                            }
                        }
                    }
                }
            } else if (opcao.equals("8")) {
                if (!buffer.podeDesfazer()) {
                    System.out.println("Nao tem nenhuma alteracao para desfazer.");
                } else {
                    String mensagem = buffer.desfazerUltimaAlteracao();
                    System.out.println(mensagem);
                }
            } else if (opcao.equals("9")) {
                if (!buffer.podeRefazer()) {
                    System.out.println("Nao tem nenhuma alteracao para refazer.");
                } else {
                    String mensagem = buffer.refazerUltimaAlteracao();
                    System.out.println(mensagem);
                }
            } else if (opcao.equals("10")) {
                System.out.print("Digite o nome ou caminho do arquivo para salvar (ex: texto.txt): ");
                String nomeArquivo = leitor.nextLine().trim();

                if (nomeArquivo.isEmpty()) {
                    System.out.println("Nome de arquivo vazio, nada foi salvo.");
                } else {
                    // Usa BufferedWriter para gravar linha por linha sem complicar
                    try (BufferedWriter escritor = new BufferedWriter(new FileWriter(nomeArquivo))) {
                        for (int i = 1; i <= buffer.totalLinhas(); i++) {
                            escritor.write(buffer.obterLinha(i));
                            escritor.newLine();
                        }
                        System.out.println("Texto salvo em \"" + nomeArquivo + "\".");
                    } catch (IOException e) {
                        System.out.println("Nao deu para salvar o arquivo: " + e.getMessage());
                    }
                }
            } else if (opcao.equals("11")) {
                System.out.print("Digite o caminho do arquivo para carregar (ex: dados/exemplo.csv): ");
                String caminhoArquivo = leitor.nextLine().trim();

                if (caminhoArquivo.isEmpty()) {
                    System.out.println("Caminho vazio, nada foi carregado.");
                } else {
                    ArrayList<String> linhasLidas = new ArrayList<>();
                    boolean ehCsv = caminhoArquivo.toLowerCase().endsWith(".csv");

                    // Le o arquivo linha por linha de um jeito simples
                    try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
                        String linhaAtual;
                        while ((linhaAtual = br.readLine()) != null) {
                            if (ehCsv) {
                                // Troca separadores simples de CSV por " | " para ficar facil de ler e editar
                                String separador = linhaAtual.contains(";") ? ";" : ",";
                                String[] partes = linhaAtual.split(separador);
                                String linhaFormatada = "";
                                for (int i = 0; i < partes.length; i++) {
                                    linhaFormatada += partes[i].trim();
                                    if (i < partes.length - 1) {
                                        linhaFormatada += " | ";
                                    }
                                }
                                linhasLidas.add(linhaFormatada);
                            } else {
                                linhasLidas.add(linhaAtual);
                            }
                        }

                        buffer.carregarLinhas(linhasLidas);
                        System.out.println("Arquivo carregado! Total de linhas: " + buffer.totalLinhas());
                    } catch (IOException e) {
                        System.out.println("Nao deu para carregar o arquivo: " + e.getMessage());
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