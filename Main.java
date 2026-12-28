import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Informe o nome completo do cliente:");
        var nomeCliente = scanner.nextLine();
        System.out.println("Informe o saldo inicial:");
        var saldo = scanner.nextDouble();
        System.out.println("O cartão está ativo?");
        var cartaoAtivo = scanner.nextBoolean();
        System.out.printf("Cliente: %s | Saldo: %.2f%n", nomeCliente, saldo);
        int operacao;
        do {
            System.out.println("1 = Depositar | 2 = Sacar | 3 = Simular empréstimo | 4 = Ver saldo | 0 = Sair");
            operacao = scanner.nextInt();
            switch (operacao) {
                case 0 -> System.out.printf("Atendimento encerrado. Obrigado, %s!%n", nomeCliente);
                case 1 -> {
                    System.out.println("Informe o valor do depósito:");
                    var valorDeposito = scanner.nextDouble();
                    saldo += valorDeposito;
                    System.out.printf("Saldo atual: %.2f%n", saldo);
                }
                case 2 -> {
                    System.out.println("Informe o valor do saque:");
                    var valorSaque = scanner.nextDouble();
                    if (!cartaoAtivo) {
                        System.out.println("Saque negado: cartão inativo.");
                    } else if (valorSaque > saldo) {
                        System.out.println("Saque negado: saldo insuficiente.");
                    } else {
                        saldo -= valorSaque;
                        System.out.printf("Saque aprovado!%n Saldo atual: %.2f%n", saldo);
                    }
                }
                case 3 -> {
                    System.out.println("Informe o valor do empréstimo:");
                    var valorEmprestimo = scanner.nextDouble();
                    System.out.println("Informe o número de meses:");
                    var numeroMeses = scanner.nextInt();
                    var parcela = (valorEmprestimo / numeroMeses);
                    var totalPagoSimulacao = 0.00;
                    for (int mes = 1; mes <= numeroMeses; mes++) {
                        totalPagoSimulacao += parcela;
                        System.out.printf("Mês %d: parcela %.2f | Total pago %.2f %n", mes, parcela, totalPagoSimulacao);
                    }
                }
                case 4 -> System.out.printf("Saldo atual: %.2f%n",saldo);
                default -> System.out.println("Opção inválida.");
            }
        } while (operacao != 0);
    }
}
