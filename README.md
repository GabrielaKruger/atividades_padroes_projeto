# Atividade 004 — Abstract Factory

## Sistema de Cafeteria

Implementação do padrão de projeto **Abstract Factory** para criação de famílias de produtos compatíveis em uma cafeteria.

### Famílias implementadas

- Traditional
  - TraditionalCoffee
  - TraditionalDessert
- Fitness
  - FitnessCoffee
  - FitnessDessert
- Premium
  - PremiumCoffee
  - PremiumDessert
- Vegan (desafio adicional)
  - VeganCoffee
  - VeganDessert

### Estrutura

- `Coffee` — abstração para cafés.
- `Dessert` — abstração para sobremesas.
- `ComboFactory` — fábrica abstrata.
- `TraditionalComboFactory` — cria produtos Traditional.
- `FitnessComboFactory` — cria produtos Fitness.
- `PremiumComboFactory` — cria produtos Premium.
- `VeganComboFactory` — cria produtos Vegan.
- `OrderService` — trabalha somente com as abstrações.
- `Main` — demonstra todas as famílias.

### Questões para reflexão

**a) Qual problema existente no código inicial foi resolvido?**

O código inicial criava diretamente as classes concretas `TraditionalCoffee` e `TraditionalDessert`. Com o crescimento do sistema, isso faria a classe de pedidos conhecer cada implementação. O Abstract Factory separa a criação dos objetos da utilização deles, fazendo com que `OrderService` dependa apenas das abstrações.

**b) Qual a diferença entre Factory Method e Abstract Factory?**

Factory Method normalmente define um método para criar um produto e permite que subclasses decidam qual produto concreto será criado. Abstract Factory fornece uma interface para criar uma família de produtos relacionados ou compatíveis.

**c) Onde está a fábrica abstrata?**

A fábrica abstrata está na interface `ComboFactory`, que define os métodos `createCoffee()` e `createDessert()`.

**d) O que representa uma família de objetos?**

Cada linha de produtos representa uma família: Traditional, Fitness, Premium e Vegan. Cada família possui um café e uma sobremesa que pertencem à mesma linha.

**e) Como o Abstract Factory ajuda a manter a consistência?**

Cada fábrica concreta cria somente produtos pertencentes à sua própria família. Assim, uma `TraditionalComboFactory` sempre cria `TraditionalCoffee` e `TraditionalDessert`, evitando combinações incompatíveis.
