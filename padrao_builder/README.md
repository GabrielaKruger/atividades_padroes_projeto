# Atividade 005 - Padrão Builder

Projeto Java para demonstrar a criação de pizzas usando o padrão Builder.

## Estrutura

- `Pizza`: representa a pizza final
- `PizzaBuilder`: monta a pizza passo a passo
- `Main`: demonstra a criação das pizzas

## Como executar

```bash
javac *.java
java Main
```

## Respostas para reflexão

### a) Qual problema existente na criação da pizza foi resolvido pelo Builder?
O problema era o uso de um construtor com muitos parâmetros, o que tornava a criação da pizza pouco legível e sujeita a erros. O Builder permite montar o objeto de forma clara, configurando apenas os ingredientes desejados.

### b) Qual a principal vantagem do Builder em relação a um construtor com muitos parâmetros?
A principal vantagem é a legibilidade e a flexibilidade. O código fica mais fácil de entender e não exige informar todos os dados em uma ordem específica, além de facilitar a adição de novos ingredientes.

### c) Onde está o Builder na sua implementação?
O Builder está na classe `PizzaBuilder`, que encapsula a lógica de configuração dos atributos da pizza e retorna a pizza montada pelo método `build()`.

### d) Qual o papel do método `build()`?
O método `build()` finaliza a montagem e retorna a pizza pronta, já com todos os atributos configurados de acordo com as escolhas do cliente.

### e) Em quais situações o padrão Builder é mais indicado do que um construtor tradicional?
O Builder é mais indicado quando o objeto possui muitos atributos opcionais, quando a criação é complexa, quando é importante manter o código legível e quando novos componentes podem ser adicionados ao longo do tempo sem aumentar a dificuldade de uso.

### Observação

Este projeto também atende ao desafio adicional, incluindo ingredientes doces como chocolate, morango e leite condensado, sem precisar alterar toda a estrutura do sistema.
