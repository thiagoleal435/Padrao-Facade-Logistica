# Padrao-Facade-Logistica

Exemplo em Java do padrão Facade para simplificar o processamento de pedidos de uma loja de comércio eletrônico.

## Problema e objetivo

Um pedido depende de três serviços: estoque, pagamento e remessa. Sem uma fachada, o cliente precisa conhecer e coordenar cada serviço. `PedidoFacade` oferece um único ponto de entrada e executa as etapas na ordem necessária: verifica o estoque, processa o pagamento e, se ambos forem aprovados, envia o produto.

## Estrutura

- `src/main/java/Produto.java`: modelo simples do produto, com identificador e nome.
- `src/main/java/ServicoEstoque.java`: simula a consulta de disponibilidade.
- `src/main/java/ServicoPagamento.java`: simula a aprovação do pagamento.
- `src/main/java/ServicoRemessa.java`: simula o envio do produto.
- `src/main/java/PedidoFacade.java`: coordena os serviços e interrompe o fluxo se estoque ou pagamento falhar.
- `src/main/java/Main.java`: demonstra o processamento de um pedido usando somente a Facade.

Os serviços são simulações: estoque e pagamento retornam sucesso, e nenhuma conexão externa é realizada. A lógica da Facade, inclusive as saídas para falha, pode ser observada alterando temporariamente os retornos simulados.

## Como executar

Execute os comandos na raiz do repositório, com o JDK instalado e `javac`/`java` disponíveis no `PATH`:

```text
javac -d out src/main/java/Produto.java src/main/java/ServicoEstoque.java src/main/java/ServicoPagamento.java src/main/java/ServicoRemessa.java src/main/java/PedidoFacade.java src/main/java/Main.java
java -cp out Main
```

A execução mostra o início do pedido, a consulta de estoque, a aprovação do pagamento, o envio e a confirmação final.

## Responsabilidades e padrão escolhido

Facade é adequada porque oferece ao cliente uma operação simples para um fluxo que envolve vários serviços. `Main` não precisa conhecer a ordem nem chamar cada serviço diretamente; essa coordenação fica em `PedidoFacade`. Cada serviço mantém sua responsabilidade específica, e o produto é passado às etapas que precisam dele.

## Avaliação da resposta inicial e melhoria aplicada

Uma solução que apenas chama os serviços diretamente em `Main` deixaria a coordenação espalhada no cliente e não demonstraria o propósito da Facade. A melhoria centraliza a sequência em `PedidoFacade`, interrompe o processamento em caso de indisponibilidade ou pagamento recusado e mantém os serviços como simulações pequenas, conforme o escopo do exercício.

## Roteiro reutilizável para exercícios semelhantes

Ao documentar outra solução baseada em um padrão de projeto, adapte este roteiro:

1. **Problema e objetivo:** explique o que precisa ser simplificado ou centralizado e quais comportamentos o enunciado exige.
2. **Padrão escolhido:** justifique por que o padrão atende ao problema sem adicionar complexidade desnecessária.
3. **Responsabilidades:** descreva cada classe, o fluxo entre elas e como o cliente acessa o resultado.
4. **Execução e resultado:** informe dependências, comandos de execução e o que deve ser observado.
5. **Avaliação da resposta inicial:** indique o que ficou incompleto, excessivo ou diferente do enunciado.
6. **Melhoria aplicada:** relacione cada ajuste ao requisito atendido e à simplicidade da solução.

### Modelo curto de reflexão

**O que a IA fez e por que não serviu totalmente:** [limitação, excesso, omissão ou diferença em relação ao enunciado].

**Por que meu ajuste melhorou:** [como a alteração atende melhor aos requisitos e ao padrão pedido].

## Prompts para pedir orientação sem receber a solução

Para praticar por conta própria, peça orientação explicitamente: não peça para a IA escrever o programa, entregar a solução final ou alterar arquivos. Avance uma etapa por vez e só solicite uma nova pista depois de tentar.

### Prompt inicial

> Quero resolver este exercício por conta própria. Não escreva código, não forneça a solução pronta e não altere meus arquivos. Ajude-me a entender os requisitos, os conceitos que devo estudar e as decisões que preciso tomar. Faça perguntas orientadoras e dê apenas uma próxima pista por vez. Espere minha tentativa antes de avançar.

### Prompt para avançar uma etapa

> Considerando o que já tentei e o requisito [descreva o requisito], indique somente o próximo passo que devo investigar. Não implemente nem escreva a resposta por mim. Explique como posso verificar se minha própria tentativa está correta e espere meu retorno.

### Prompt para revisar uma tentativa

> Compare minha tentativa com os requisitos do enunciado. Não reescreva o código nem apresente uma solução completa. Aponte primeiro o requisito que ainda não atendi, explique o problema com uma pista e sugira um teste ou pergunta que me ajude a corrigi-lo.

Adapte esses limites apenas se quiser que a IA deixe o papel de tutora e passe a implementar a solução.

## Histórico de commits como documentação

O histórico deve contar, em ordem, como a solução evoluiu. Antes de finalizar, pergunte: **“Quem lê o histórico de commits consegue entender as etapas e as decisões da solução?”**

- Faça um commit curto em português para cada etapa implementada; não registre etapas que não foram realizadas.
- Agrupe somente alterações correlatas da mesma etapa e use a mensagem para resumir o conjunto.
- Use comentários no código para explicar decisões que não sejam óbvias; comentários de linha no GitHub podem detalhar decisões pontuais.
- Revise a sequência completa de mensagens para confirmar que ela conta a evolução da solução.

Exemplo de sequência para este exercício:

1. `Adiciona modelo de produto`
2. `Simula consulta de disponibilidade em estoque`
3. `Simula processamento de pagamento`
4. `Simula envio do produto ao cliente`
5. `Coordena pedido com padrão Facade`
6. `Demonstra processamento de pedido`
7. `Documenta a solução e o roteiro reutilizável`
