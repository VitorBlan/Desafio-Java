# Desafio-Java

![Diagrama UML das classes Program e Account](uml.svg)

Exercício de **encapsulamento** em Java: um programa simples de conta bancária que roda no terminal.

## O que o programa faz

1. Pede o número da conta e o nome do titular.
2. Pergunta se vai ter depósito inicial (s/n) e, se tiver, pede o valor.
3. Mostra os dados da conta.
4. Pede um valor para depósito e mostra os dados atualizados.
5. Pede um valor para saque. Todo saque cobra uma taxa de **5.00**.

## Como o código está organizado

- `src/entities/Account.java`: a classe da conta bancária.
- `src/application/Program.java`: o programa principal, que lê os dados digitados e usa a conta.

## O que eu pratiquei

- **Encapsulamento:** os atributos `numero`, `titular` e `saldo` são `private`, então nenhum código de fora da classe consegue mexer neles diretamente.
- **Getters e setters só onde faz sentido:**
  - o titular tem `get` e `set`, porque o nome pode mudar;
  - o número tem só `get`, porque a conta não troca de número;
  - o saldo tem só `get`, porque só muda por `deposit` (depósito) e `withdraw` (saque).
- **Sobrecarga de construtores:** um construtor cria a conta sem depósito inicial e outro cria com depósito inicial.
- **`toString`:** monta o texto com os dados da conta, com o saldo em 2 casas decimais.

## Como rodar

Abra o projeto numa IDE Java (Eclipse, IntelliJ ou VS Code) e execute a classe `Program`.
