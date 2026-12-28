# Mini Atendimento Bancário

Programa de console em Java que simula o atendimento básico de um cliente de banco pelo terminal.

## O que ele faz

- Lê o nome completo do cliente, o saldo inicial e se o cartão está ativo
- Menu que se repete até o cliente escolher sair:
  - **Saque**, com validação de cartão ativo e saldo suficiente
  - **Depósito**, somando ao saldo
  - **Consulta de saldo**
  - **Simulação de empréstimo**, mostrando a parcela mês a mês e o total pago, sem mexer no saldo
- Trata opção inválida sem encerrar o programa
- Se despede do cliente pelo nome, mostrando o saldo final

## Conceitos praticados

- Entrada de dados com `Scanner`, incluindo nome completo com espaços
- Decisão com `if/else` em cadeia e `switch`
- Repetição com `for` e `do while`
- Acumulador para somar parcelas sem alterar o saldo

## Como rodar

Com o Java instalado, na pasta do projeto:

    javac Main.java
    java Main

## Contexto

Projeto de estudo do bootcamp Java com IA da DIO em parceria com o Itaú, escrito durante a transição de carreira para a área bancária.