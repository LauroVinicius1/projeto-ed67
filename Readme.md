# projeto-ed67
Editor de texto utilizando estruturas de dados em Java

v0.1 - Adicionar uma linha de texto no final e mostrar o que já foi escrito.
v0.2 - Adiciona a opção de exibir todas as linhas do texto numeradas a partir de 1, facilitando localizar cada linha para as próximas edições.
v0.3 - exibir todas as linhas do texto numeradas a partir de 1, facilitando localizar cada linha para as próximas edições.
v0.4 - opção de escolher o número de uma linha já existente e trocar o texto dela por um novo, verificando de forma simples se há linhas escritas, se o usuário digitou um número válido e se ele está dentro do intervalo (1 até o total de linhas).
v0.5 - opção de escolher o número de uma linha existente e removê-la do texto, fazendo as linhas seguintes subirem na numeração de forma simples e conferindo se há linhas e se o número informado é válido.
v0.6 - Adiciona a opção de inserir uma nova linha em qualquer posição escolhida pelo usuário (1 até linhas.size() + 1, permitindo colocar no começo, no meio ou no final), empurrando as linhas seguintes para baixo.
v0.7 - buscar uma palavra ou frase digitada pelo usuário dentro das linhas do texto e mostrar apenas as linhas que combinam, junto com o número de cada linha e o texto completo.
v0.8 - 8: Desfazer (undo) para voltar passo a passo as últimas alterações feitas no texto (adicionar no final, editar linha, remover linha e inserir em posição), guardando o estado anterior de cada alteração simples.
v0.9 - 9: Refazer alteracao (redo) para reaplicar uma alteração que foi desfeita com undo, guardando também o texto novo quando a linha é editada para conseguir voltar ele de novo. Se uma edição nova acontecer depois de usar o undo, a pilha/lista de redo é limpa para não misturar caminhos diferentes.
v1.0 - 10: Salvar texto em arquivo para gravar todas as linhas atuais do editor em um arquivo no disco (por exemplo texto.txt ou o nome/caminho que o usuário informar), usando FileWriter / BufferedWriter de forma simples e tratando erros de escrita com try-catch
v1.1 - Adiciona a opção 11 - Carregar texto ou CSV de arquivo para ler um arquivo do disco (como um .txt comum ou um CSV estilo dados/exemplo.csv
), trazendo as linhas para o editor; se o arquivo terminar em .csv (ou tiver ponto e vírgula/vírgula como separador simples), formata cada coluna de um jeito legível para o editor de texto sem complicar com parsers pesados.

Componentes da Equipe:
- Darley Miranda
- Davi dos Santos
- Lauro Vinícius 
- Luan Lima 
- Marcos Lobato
