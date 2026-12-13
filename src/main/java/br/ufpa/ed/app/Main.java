package br.ufpa.ed.app;

import java.io.IOException;
import java.util.Scanner;

import br.ufpa.ed.estruturas.EstruturaVaziaException;
import br.ufpa.ed.estruturas.ListaSimples;
import br.ufpa.ed.servico.EditorTexto;

public class Main {
    private static final String ARQUIVO_INICIAL = "dados/exemplo.csv";

    public static void main(String[] args) {
        EditorTexto editor = new EditorTexto();
        Scanner leitor = new Scanner(System.in);
        boolean rodando = true;

        System.out.println("=== Editor de Texto Simples (1.3) ===");

        // Carga inicial obrigatoria: a demonstracao ja comeca com dados do CSV
        try {
            int qtdInicial = editor.carregarDeArquivo(ARQUIVO_INICIAL);
            System.out.println("Carga inicial concluida (" + ARQUIVO_INICIAL + "): " + qtdInicial + " linha(s) carregada(s).");
        } catch (IOException e) {
            System.out.println("Aviso: nao foi possivel carregar " + ARQUIVO_INICIAL + " (" + e.getMessage() + "). Iniciando editor vazio.");
        }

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
            System.out.println("12 - Colocar linha na fila");
            System.out.println("13 - Aplicar proxima linha da fila");
            System.out.println("14 - Aplicar todas as linhas da fila (" + editor.tamanhoFila() + " na fila)");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");

            String opcao = leitor.nextLine().trim();

            if (opcao.equals("1")) {
                System.out.print("Digite a linha: ");
                String novaLinha = leitor.nextLine();
                editor.adicionarLinha(novaLinha);
                System.out.println("Linha adicionada.");
            } else if (opcao.equals("2")) {
                System.out.println("\n--- Texto atual ---");
                if (editor.estaVazio()) {
                    System.out.println("(nenhuma linha escrita ainda)");
                } else {
                    for (int i = 1; i <= editor.totalLinhas(); i++) {
                        System.out.println(editor.obterLinha(i));
                    }
                }
            } else if (opcao.equals("3")) {
                System.out.println("\n--- Linhas numeradas ---");
                if (editor.estaVazio()) {
                    System.out.println("(nenhuma linha escrita ainda)");
                } else {
                    for (int i = 1; i <= editor.totalLinhas(); i++) {
                        System.out.println(i + ": " + editor.obterLinha(i));
                    }
                }
            } else if (opcao.equals("4")) {
                if (editor.estaVazio()) {
                    System.out.println("Nao ha linhas para editar ainda.");
                } else {
                    System.out.print("Numero da linha para editar (1 a " + editor.totalLinhas() + "): ");
                    String entrada = leitor.nextLine().trim();
                    try {
                        int num = Integer.parseInt(entrada);
                        if (num < 1 || num > editor.totalLinhas()) {
                            System.out.println("Numero fora do intervalo.");
                        } else {
                            System.out.println("Texto atual: " + editor.obterLinha(num));
                            System.out.print("Novo texto: ");
                            String novoTexto = leitor.nextLine();
                            editor.editarLinha(num, novoTexto);
                            System.out.println("Linha " + num + " editada.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Digite apenas um numero valido.");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Indice invalido.");
                    }
                }
            } else if (opcao.equals("5")) {
                if (editor.estaVazio()) {
                    System.out.println("Nao ha linhas para remover ainda.");
                } else {
                    System.out.print("Numero da linha para remover (1 a " + editor.totalLinhas() + "): ");
                    String entrada = leitor.nextLine().trim();
                    try {
                        int num = Integer.parseInt(entrada);
                        if (num < 1 || num > editor.totalLinhas()) {
                            System.out.println("Numero fora do intervalo.");
                        } else {
                            String removida = editor.removerLinha(num);
                            System.out.println("Linha " + num + " removida: \"" + removida + "\"");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Digite apenas um numero valido.");
                    } catch (EstruturaVaziaException | IndexOutOfBoundsException e) {
                        System.out.println(e.getMessage());
                    }
                }
            } else if (opcao.equals("6")) {
                int maxPos = editor.totalLinhas() + 1;
                System.out.print("Posicao para inserir (1 a " + maxPos + "): ");
                String entrada = leitor.nextLine().trim();
                try {
                    int pos = Integer.parseInt(entrada);
                    if (pos < 1 || pos > maxPos) {
                        System.out.println("Posicao fora do intervalo.");
                    } else {
                        System.out.print("Digite a linha: ");
                        String linha = leitor.nextLine();
                        editor.inserirLinha(pos, linha);
                        System.out.println("Linha inserida na posicao " + pos + ".");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Digite apenas um numero valido.");
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("Posicao invalida.");
                }
            } else if (opcao.equals("7")) {
                if (editor.estaVazio()) {
                    System.out.println("Nao ha linhas para buscar ainda.");
                } else {
                    System.out.print("Palavra ou frase para buscar: ");
                    String termo = leitor.nextLine();
                    if (termo.isEmpty()) {
                        System.out.println("Digite algum texto para buscar.");
                    } else {
                        ListaSimples<String> resultados = editor.buscar(termo);
                        if (resultados.estaVazia()) {
                            System.out.println("Nada encontrado com \"" + termo + "\".");
                        } else {
                            System.out.println("\n--- Resultados ---");
                            for (String item : resultados) {
                                System.out.println(item);
                            }
                        }
                    }
                }
            } else if (opcao.equals("8")) {
                System.out.println(editor.desfazer());
            } else if (opcao.equals("9")) {
                System.out.println(editor.refazer());
            } else if (opcao.equals("10")) {
                System.out.print("Nome ou caminho do arquivo para salvar (ex: texto.txt): ");
                String caminho = leitor.nextLine().trim();
                if (caminho.isEmpty()) {
                    System.out.println("Nome de arquivo vazio.");
                } else {
                    try {
                        editor.salvarEmArquivo(caminho);
                        System.out.println("Arquivo salvo em \"" + caminho + "\".");
                    } catch (IOException e) {
                        System.out.println("Erro ao salvar arquivo: " + e.getMessage());
                    }
                }
            } else if (opcao.equals("11")) {
                System.out.print("Caminho do arquivo para carregar (ex: dados/exemplo.csv): ");
                String caminho = leitor.nextLine().trim();
                if (caminho.isEmpty()) {
                    System.out.println("Caminho vazio.");
                } else {
                    try {
                        int qtd = editor.carregarDeArquivo(caminho);
                        System.out.println("Carregado com sucesso! Linhas no editor: " + qtd);
                    } catch (IOException e) {
                        System.out.println("Erro ao carregar arquivo: " + e.getMessage());
                    }
                }
            } else if (opcao.equals("12")) {
                System.out.print("Digite a linha para colocar na fila: ");
                String linhaFila = leitor.nextLine();
                editor.enfileirarLinha(linhaFila);
                System.out.println("Linha colocada na fila (" + editor.tamanhoFila() + " pendente(s)).");
            } else if (opcao.equals("13")) {
                System.out.println(editor.processarProximaDaFila());
            } else if (opcao.equals("14")) {
                if (!editor.temFilaPendente()) {
                    System.out.println("Nao ha linhas na fila para aplicar.");
                } else {
                    int total = editor.processarTodaAFila();
                    System.out.println("Aplicou " + total + " linha(s) da fila.");
                }
            } else if (opcao.equals("0")) {
                rodando = false;
                System.out.println("Saindo do editor...");
            } else {
                System.out.println("Opcao invalida, tente de novo.");
            }
        }

        leitor.close();
    }
}

