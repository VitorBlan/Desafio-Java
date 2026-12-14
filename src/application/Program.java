package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Account;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Account conta;

		System.out.print("Digite o numero da conta: ");
		int numero = sc.nextInt();

		System.out.print("Digite o titular da conta: ");
		sc.nextLine();

		String titular = sc.nextLine();
		System.out.print("Havera deposito inicial (s/n)? ");
		char resposta = sc.next().charAt(0);
		if (resposta == 's' || resposta == 'S') {

			System.out.print("Digite o valor do deposito inicial: ");
			double depositoInicial = sc.nextDouble();

			conta = new Account(numero, titular, depositoInicial);
		} else {

			conta = new Account(numero, titular);

		}

		System.out.println();
		System.out.println("Dados da conta:");
		System.out.println(conta.toString());

		System.out.println();
		System.out.print("Digite um valor para deposito: ");
		double valorDeposito = sc.nextDouble();
		conta.deposit(valorDeposito);


		System.out.println("Dados da conta atualizados:");
		System.out.println(conta.toString());

		System.out.println();
		System.out.print("Digite um valor para saque: ");
		double valorSaque = sc.nextDouble();
		conta.withdraw(valorSaque);


		sc.close();
	}
}
