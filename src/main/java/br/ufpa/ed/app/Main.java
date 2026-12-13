package br.ufpa.ed.app;

import br.ufpa.ed.estruturas.EstruturaVaziaException;
import br.ufpa.ed.estruturas.ListaSimples;
import br.ufpa.ed.servico.EditorTexto;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EditorTexto editor = new EditorTexto();
        Path csvDemo = Paths.get("dados", "exemplo.csv");
        editor.carregarDemoCsv(csvDemo);

        System.out.println("=== Editor de Texto - Versao 1.4 ===");
        System.out.println("Demo carregada com " + editor.totalLinhas() + " linha(s).");

        try (Scanner scanner = new Scanner(System.in)) {
            boolean executando = true;
            while (executando) {
                exibirMenu();
                System.out.print("Escolha uma opcao: ");
                String entrada = scanner.nextLine().trim();

                switch (entrada) {
                    case "1":
                        System.out.print("Digite o texto da linha: ");
                        editor.adicionarLinha(scanner.nextLine());
                        System.out.println("Linha adicionada.");
                        break;
                    case "2":
                        exibirLinhas(editor);
                        break;
                    case "3":
                        System.out.print("Numero da linha: ");
                        int numEdit = lerInteiro(scanner);
                        System.out.print("Novo texto: ");
                        String novoTexto = scanner.nextLine();
                        try {
                            editor.editarLinha(numEdit, novoTexto);
                            System.out.println("Linha atualizada.");
                        } catch (EstruturaVaziaException | IndexOutOfBoundsException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;
                    case "4":
                        System.out.print("Numero da linha a remover: ");
                        int numRem = lerInteiro(scanner);
                        try {
                            String removida = editor.removerLinha(numRem);
                            System.out.println("Removida: " + removida);
                        } catch (EstruturaVaziaException | IndexOutOfBoundsException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;
                    case "5":
                        System.out.print("Posicao (1 a " + (editor.totalLinhas() + 1) + "): ");
                        int pos = lerInteiro(scanner);
                        System.out.print("Texto da linha: ");
                        String textoIns = scanner.nextLine();
                        try {
                            editor.inserirLinha(pos, textoIns);
                            System.out.println("Linha inserida.");
                        } catch (IndexOutOfBoundsException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;
                    case "6":
                        System.out.print("Termo de busca: ");
                        ListaSimples<String> achados = editor.buscar(scanner.nextLine());
                        if (achados.estaVazia()) {
                            System.out.println("Nenhuma linha encontrada.");
                        } else {
                            for (int i = 0; i < achados.tamanho(); i++) {
                                System.out.println(achados.obter(i));
                            }
                        }
                        break;
                    case "7":
                        System.out.println(editor.desfazer() ? "Desfeito." : "Nada para desfazer.");
                        break;
                    case "8":
                        System.out.println(editor.refazer() ? "Refeito." : "Nada para refazer.");
                        break;
                    case "9":
                        System.out.print("Caminho do arquivo para salvar: ");
                        String caminhoSalvar = scanner.nextLine().trim();
                        try {
                            editor.salvarEmArquivo(Paths.get(caminhoSalvar));
                            System.out.println("Arquivo salvo.");
                        } catch (IOException e) {
                            System.out.println("Erro ao salvar: " + e.getMessage());
                        }
                        break;
                    case "10":
                        System.out.print("Caminho do arquivo (.txt ou .csv): ");
                        String caminhoCarregar = scanner.nextLine().trim();
                        try {
                            int qtd = editor.carregarArquivo(Paths.get(caminhoCarregar));
                            System.out.println("Linhas carregadas: " + qtd);
                        } catch (IOException e) {
                            System.out.println("Erro ao carregar: " + e.getMessage());
                        }
                        break;
                    case "11":
                        System.out.print("Comando para enfileirar: ");
                        editor.enfileirarComando(scanner.nextLine());
                        System.out.println("Comando enfileirado.");
                        break;
                    case "12":
                        try {
                            String proc = editor.processarProximoComando();
                            System.out.println("Processado: " + proc);
                        } catch (EstruturaVaziaException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;
                    case "0":
                        executando = false;
                        break;
                    default:
                        System.out.println("Opcao invalida.");
                }
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n1 - Adicionar linha");
        System.out.println("2 - Exibir linhas");
        System.out.println("3 - Editar linha");
        System.out.println("4 - Remover linha");
        System.out.println("5 - Inserir em posicao");
        System.out.println("6 - Buscar");
        System.out.println("7 - Desfazer (Undo)");
        System.out.println("8 - Refazer (Redo)");
        System.out.println("9 - Salvar arquivo");
        System.out.println("10 - Carregar TXT/CSV");
        System.out.println("11 - Enfileirar comando");
        System.out.println("12 - Processar proximo comando");
        System.out.println("0 - Sair");
    }

    private static void exibirLinhas(EditorTexto editor) {
        if (editor.totalLinhas() == 0) {
            System.out.println("(Vazio)");
            return;
        }
        for (int i = 1; i <= editor.totalLinhas(); i++) {
            System.out.println(i + ": " + editor.obterLinha(i));
        }
    }

    private static int lerInteiro(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}