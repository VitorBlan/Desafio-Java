package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Account;

// Programa principal: conversa com o usuario e usa a classe Account.
public class Program {

	public static void main(String[] args) {

		// Locale.US faz o programa usar ponto como separador decimal (ex: 100.50).
		Locale.setDefault(Locale.US);
		// Scanner le o que o usuario digita no teclado.
		Scanner sc = new Scanner(System.in);
		// A variavel conta e declarada aqui e criada mais abaixo, dentro do if/else.
		Account conta;

		System.out.print("Digite o numero da conta: ");
		int numero = sc.nextInt();

		System.out.print("Digite o titular da conta: ");
		// Esse nextLine "limpa" o Enter que sobrou depois do nextInt,
		// senao o proximo nextLine leria uma linha vazia.
		sc.nextLine();

		// nextLine le a linha inteira, entao aceita nome com espaco (ex: Maria Silva).
		String titular = sc.nextLine();
		System.out.print("Havera deposito inicial (s/n)? ");
		// Le a resposta e pega so o primeiro caractere.
		char resposta = sc.next().charAt(0);
		if (resposta == 's' || resposta == 'S') {

			// Tem deposito inicial: usa o construtor com 3 argumentos.
			System.out.print("Digite o valor do deposito inicial: ");
			double depositoInicial = sc.nextDouble();

			conta = new Account(numero, titular, depositoInicial);
		} else {

			// Nao tem deposito inicial: usa o construtor com 2 argumentos.
			conta = new Account(numero, titular);

		}

		// Mostra os dados da conta (usa o metodo toString da classe Account).
		System.out.println();
		System.out.println("Dados da conta:");
		System.out.println(conta.toString());

		// Le um valor e deposita na conta. O saldo so muda pelo metodo deposit,
		// porque o atributo saldo e privado (encapsulamento).
		System.out.println();
		System.out.print("Digite um valor para deposito: ");
		double valorDeposito = sc.nextDouble();
		conta.deposit(valorDeposito);


		System.out.println("Dados da conta atualizados:");
		System.out.println(conta.toString());

		// Le um valor e saca da conta (o metodo withdraw ja desconta a taxa de 5.00).
		System.out.println();
		System.out.print("Digite um valor para saque: ");
		double valorSaque = sc.nextDouble();
		conta.withdraw(valorSaque);


		// Fecha o Scanner no fim do programa.
		sc.close();
	}
}
