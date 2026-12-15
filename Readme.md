# Editor de Texto em Java

Editor de texto via terminal desenvolvido em Java, evoluindo por versões incrementais até uma estrutura completa com tipos genéricos, hierarquia de classes, exceções próprias e estruturas de dados implementadas do zero.

## Versões

- **v0.1** \- Adiciona uma linha de texto no final e mostra o que já foi escrito.  
- **v0.2** \- Adiciona a opção de exibir todas as linhas do texto numeradas a partir de `1`, facilitando localizar cada linha para as próximas edições.  
- **v0.3** \- Mantém e consolida a exibição das linhas numeradas a partir de `1` para facilitar a navegação no texto.  
- **v0.4** \- Adiciona a opção de escolher o número de uma linha já existente e trocar o texto dela por um novo, verificando de forma simples se há linhas escritas, se o usuário digitou um número válido e se ele está dentro do intervalo (`1` até o total de linhas).  
- **v0.5** \- Adiciona a opção de escolher o número de uma linha existente e removê-la do texto, fazendo as linhas seguintes subirem na numeração de forma simples e conferindo se há linhas e se o número informado é válido.  
- **v0.6** \- Adiciona a opção de inserir uma nova linha em qualquer posição escolhida pelo usuário (`1` até `linhas.size() + 1`, permitindo colocar no começo, no meio ou no final), empurrando as linhas seguintes para baixo.  
- **v0.7** \- Adiciona a busca por uma palavra ou frase digitada pelo usuário dentro das linhas do texto, mostrando apenas as linhas que combinam junto com o número de cada linha e o texto completo.  
- **v0.8** \- Adiciona a opção `8 - Desfazer (undo)` para voltar passo a passo as últimas alterações feitas no texto (adicionar no final, editar linha, remover linha e inserir em posição), guardando o estado anterior de cada alteração simples.  
- **v0.9** \- Adiciona a opção `9 - Refazer alteração (redo)` para reaplicar uma alteração que foi desfeita com `undo`, guardando também o texto novo quando a linha é editada para conseguir voltar ele de novo. Se uma edição nova acontecer depois de usar o `undo`, a pilha/lista de `redo` é limpa para não misturar caminhos diferentes.  
- **v1.0** \- Adiciona a opção `10 - Salvar texto em arquivo` para gravar todas as linhas atuais do editor em um arquivo no disco (por exemplo `texto.txt` ou o nome/caminho que o usuário informar), usando `FileWriter` / `BufferedWriter` de forma simples e tratando erros de escrita com `try-catch`.  
- **v1.1** \- Adiciona a opção `11 - Carregar texto ou CSV de arquivo` para ler um arquivo do disco (como um `.txt` comum ou um CSV estilo `dados/exemplo.csv`), trazendo as linhas para o editor; se o arquivo terminar em `.csv` (ou tiver ponto e vírgula/vírgula como separador simples), formata cada coluna de um jeito legível para o editor de texto sem complicar com parsers pesados.  
- **v1.2** \- Adiciona a estrutura de dados `FilaSimples`, que guarda uma fila de comandos/tarefas pendentes para processar em ordem (`FIFO`, quem entra primeiro sai primeiro), permitindo enfileirar ações/comandos ou processar a fila de tarefas em lote no menu.  
- **v1.3** \- Reformulação completa com estruturas feitas do zero usando genéricos `<E>`, hierarquização de pacotes/classes e exceção própria (`EstruturaVaziaException`).
- **v1.4 (Final)** \- Mudanças no Main.java para supporte de leitura csv, intrudução dos slides + relatorio, exemplo.csv para popular o app com dados na inicialização e adição de 24 testes com JUnit5 + Maven.

## Como Compilar, Testar e Executar

### Requisitos

- Java JDK (versão 17 ou superior) instalado e configurado no `PATH`.
- Apache Maven (versão 3.8 ou superior) instalado e configurado no `PATH` (opcional, recomendado para build e testes).

### Opção 1: Usando Maven (na raiz do repositório)

- **Compilar o projeto:**
  `mvn clean compile`
- **Executar a suíte de testes unitários (JUnit 5):**
  `mvn test`
- **Executar o sistema no console:**
  `mvn exec:java`

### Opção 2: Sem Maven (usando apenas javac / java)

- **Windows (PowerShell):**
  `javac -encoding UTF-8 -d out/main (Get-ChildItem -Path src/main/java -Filter *.java -Recurse | ForEach-Object FullName)`
  `java "-Dfile.encoding=UTF-8" -cp out/main br.ufpa.ed.app.Main`

- **Linux / macOS (Bash):**
  `javac -encoding UTF-8 -d out/main $(find src/main/java -name "*.java")`
  `java -Dfile.encoding=UTF-8 -cp out/main br.ufpa.ed.app.Main`

## Roteiro Rápido de Uso

1. **Inicialização automática:** Execute o sistema (`mvn exec:java` ou via `java`). O editor carregará automaticamente os dados iniciais de `dados/exemplo.csv`.
2. **Visualizar o texto:** Digite `3` no menu principal para exibir todas as linhas numeradas a partir de `1`.
3. **Inserir e editar linhas:**
   - Digite `1` para adicionar uma nova linha ao final do documento.
   - Digite `6` para inserir uma linha em uma posição específica (início, meio ou fim).
   - Digite `4` para alterar o texto de uma linha existente ou `5` para removê-la.
4. **Desfazer e Refazer (Pilhas LIFO):**
   - Digite `8` para desfazer (`undo`) a última alteração realizada.
   - Digite `9` para reaplicar (`redo`) uma alteração desfeita.
5. **Processamento em lote (Fila FIFO):**
   - Digite `12` duas ou três vezes seguidas para enfileirar novas linhas pendentes.
   - Digite `14` para aplicar todas as linhas da fila de uma só vez na ordem em que entraram (`FIFO`).
6. **Busca e Persistência:**
   - Digite `7` e informe uma palavra-chave para filtrar as linhas correspondentes em tempo linear `O(n)`.
   - Digite `10` para salvar o documento em disco (ex.: `saida.txt`) e `0` para encerrar.

## Uso de IA

Em conformidade com as diretrizes do projeto, declaramos que ferramentas de Inteligência Artificial Generativa (como Gemini e ChatGPT) foram utilizadas exclusivamente como apoio ao desenvolvimento nas seguintes frentes:

- **Configuração de ambiente e build:** Apoio na estruturação do projeto no padrão Apache Maven (`pom.xml`) e configuração da execução de testes com JUnit 5.
- **Refatoração e boas práticas:** Sugestão de adaptação da `ListaSimples` para lista encadeada com `Iterable<E>` (`iterator()`), otimizando buscas e gravações em arquivo de O(n²) para O(n).
- **Testes unitários e revisão:** Geração de casos de teste automatizados em JUnit 5 (cobrindo casos de borda) e revisão da organização do repositório e documentação.

Todo o código-fonte, a lógica das estruturas de dados e as decisões arquiteturais foram revisados, testados e compreendidos integralmente pelos membros da equipe.

## Componentes da Equipe

- Darley Miranda - `202606840002`
- Davi dos Santos - `202606840022`
- Lauro Vinícius - `202606840020`
- Luan Lima - `202606840006`
- Marcos Lobato - `202606840024`

