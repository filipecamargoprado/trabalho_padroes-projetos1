# RPG de Combate com Padrão Strategy

Este projeto demonstra o uso do Padrão de Projeto Comportamental **Strategy** para criar um sistema de combate flexível em um jogo de RPG. [cite_start]O objetivo é permitir que personagens possam equipar diferentes armas, alterando dinamicamente seu comportamento de ataque em tempo de execução. [cite: 6]

## O Problema

Em um RPG, diferentes personagens usam armas variadas, cada uma com um algoritmo de ataque único (dano, custo de mana, efeitos especiais). Se usássemos uma estrutura com condicionais (`if/else` ou `switch`) dentro da classe do personagem para decidir qual ataque usar, o código se tornaria rapidamente complexo, rígido e difícil de estender com novas armas.

## A Solução: Padrão de Projeto Strategy

[cite_start]O padrão Strategy resolve esse problema ao encapsular cada algoritmo de ataque (cada arma) em sua própria classe. [cite: 18] O personagem (o **Contexto**) mantém uma referência a um objeto de arma (a **Estratégia**) e delega a execução do ataque a ele.

**Benefícios aplicados:**
* [cite_start]**Flexibilidade:** Podemos trocar a arma de um personagem a qualquer momento, mudando seu comportamento de ataque sem alterar a classe do personagem. [cite: 9, 21]
* [cite_start]**Extensibilidade:** Adicionar uma nova arma com um ataque completamente diferente se resume a criar uma nova classe que implemente a interface `IWeaponStrategy`, sem modificar o código existente. [cite: 11]
* **Desacoplamento:** A classe `Personagem` não precisa conhecer os detalhes de como uma `EspadaLonga` ou um `CajadoArcano` funcionam. [cite_start]Ela apenas sabe que pode `atacar` usando a arma que estiver equipada. [cite: 10]

## Diagrama de Classes da Arquitetura

O diagrama abaixo ilustra como o padrão Strategy foi implementado.

-   **Context (`Personagem`)**: A classe que utiliza uma estratégia. Possui um método `equiparArma()` para alterar a estratégia dinamicamente.
-   **Strategy (`IWeaponStrategy`)**: A interface que define a operação comum para todas as estratégias (o método `atacar`).
-   **Concrete Strategies (`EspadaLongaStrategy`, etc.)**: As implementações concretas que encapsulam os diferentes algoritmos de ataque.

```mermaid
classDiagram
    direction BT

    class Main {
        <<Client>>
    }

    class Personagem {
        <<Context>>
        -armaEquipada: IWeaponStrategy
        +atacar(Personagem alvo)
        +equiparArma(IWeaponStrategy novaArma)
    }
    
    class Guerreiro
    class Arqueiro
    class Mago
    
    Personagem <|-- Guerreiro
    Personagem <|-- Arqueiro
    Personagem <|-- Mago

    class IWeaponStrategy {
        <<Interface>>
        <<Strategy>>
        +atacar(Personagem atacante, Personagem alvo)
    }

    Personagem o-- IWeaponStrategy : has-a

    class EspadaLongaStrategy {
        <<ConcreteStrategy>>
        +atacar(Personagem atacante, Personagem alvo)
    }
    class ArcoElficoStrategy {
        <<ConcreteStrategy>>
        +atacar(Personagem atacante, Personagem alvo)
    }
    class CajadoArcanoStrategy {
        <<ConcreteStrategy>>
        +atacar(Personagem atacante, Personagem alvo)
    }

    IWeaponStrategy <|.. EspadaLongaStrategy
    IWeaponStrategy <|.. ArcoElficoStrategy
    IWeaponStrategy <|.. CajadoArcanoStrategy
    
    Main ..> Personagem : creates
    Main ..> IWeaponStrategy : creates
```

## Como Compilar e Executar

### Pré-requisitos
-   Java Development Kit (JDK) 11 ou superior.
-   Visual Studio Code com o **Extension Pack for Java**.

### Executando pelo VS Code (Recomendado)
1.  Abra a pasta raiz do projeto (`rpg-strategy-pattern`) no VS Code.
2.  Aguarde a extensão Java inicializar.
3.  Abra o arquivo `src/com/medievalrpg/Main.java`.
4.  Clique no botão **Run** que aparece acima do método `main`.
5.  A simulação da batalha será exibida no painel do Terminal.

### Executando Manualmente pelo Terminal
1.  Abra um terminal na pasta raiz do projeto.
2.  Compile todos os arquivos `.java`:
    ```sh
    javac -d bin src/com/medievalrpg/**/*.java
    ```
3.  Execute a classe principal:
    ```sh
    java -cp bin com.medievalrpg.Main
    ```