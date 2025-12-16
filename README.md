# 💻 Exercícios de POO em Java: Sistema de Controle de Animais em um Zoológico

Este projeto visa aplicar os quatro pilares da Programação Orientada a Objetos (POO) em Java: **Abstração**, **Encapsulamento**, **Herança** e **Polimorfismo**, através da modelagem de diferentes espécies de animais em um zoológico.

## 🎯 Tema Central: Sistema de Controle de Animais em um Zoológico

O sistema deve ser capaz de gerenciar diferentes tipos de animais, registrando suas características e comportamentos específicos.

## 📝 Lista de Requisitos

A seguir, estão os requisitos para a implementação do projeto, focados na aplicação combinada dos conceitos de POO.

### Requisito 1: Modelagem do Animal Base (Abstração e Encapsulamento)

1.  Crie uma **classe abstrata** chamada `Animal`.
2.  Defina os seguintes atributos como **privados** (Encapsulamento): `nome` (String), `especie` (String) e `idade` (int).
3.  Crie um construtor para inicializar esses atributos.
4.  Implemente os métodos *getters* para todos os atributos.
5.  Crie os métodos **abstratos** `emitirSom()` (void) e `mover()` (void).

### Requisito 2: Especialização de Animais (Herança e Encapsulamento)

1.  Crie duas classes concretas: `Mamifero` e `Ave`.
2.  Ambas as classes devem **herdar** de `Animal`.
3.  Na classe `Mamifero`, adicione um atributo privado `tipoPelo` (String).
4.  Na classe `Ave`, adicione um atributo privado `envergaduraAsa` (double).
5.  Implemente os construtores de ambas as classes, chamando o construtor da superclasse.

### Requisito 3: Implementação Polimórfica (Polimorfismo e Herança)

1.  Na classe `Mamifero`, implemente o método `emitirSom()` para imprimir "Som de mamífero (ex: rugido)".
2.  Na classe `Ave`, implemente o método `emitirSom()` para imprimir "Som de ave (ex: piado)".
3.  Implemente o método `mover()` em ambas as classes com ações específicas (ex: "Correndo" para `Mamifero`, "Voando" para `Ave`).

### Requisito 4: Interface de Alimentação (Abstração - Interface)

1.  Crie uma **interface** chamada `Alimentavel`.
2.  Defina um método `alimentar(String tipoComida)` (void).
3.  Faça com que a classe `Mamifero` **implemente** a interface `Alimentavel`.
4.  Implemente o método `alimentar()` em `Mamifero` com uma mensagem específica (ex: "Mamífero comendo [tipoComida]").

### Requisito 5: Encapsulamento com Lógica de Validação

1.  No construtor da classe `Animal`, adicione uma validação para garantir que a `idade` seja sempre maior ou igual a zero.

### Requisito 6: Classe de Zoológico (Polimorfismo)

1.  Crie uma classe chamada `Zoologico`.
2.  `Zoologico` deve ter um método `simularDia(List<Animal> animais)` que itera sobre a lista e chama os métodos `emitirSom()` e `mover()` para cada animal, demonstrando o Polimorfismo.

---

## 🚀 Estrutura Sugerida

```
src/
├── com/
│   └── zoo/
│       ├── Animal.java (Classe Abstrata)
│       ├── Mamifero.java
│       ├── Ave.java
│       ├── Alimentavel.java (Interface)
│       ├── Zoologico.java
│       └── Main.java (Classe de Teste)
```

**Autor:** Manus AI
**Data:** Dezembro de 2025
