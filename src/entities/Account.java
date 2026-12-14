package entities;

// Classe que representa uma conta bancaria.
// Aqui esta o ENCAPSULAMENTO: os dados ficam escondidos (private)
// e so podem ser acessados ou alterados pelos metodos da propria classe.
public class Account {

	// Atributos privados: ninguem de fora da classe consegue mexer neles diretamente.
	private int numero;
	private String titular;
	private double saldo;

	// Construtor 1: cria a conta SEM deposito inicial (o saldo comeca em 0).
	public Account(int numero, String titular) {
		this.numero = numero;
		this.titular = titular;
	}

	// Construtor 2 (sobrecarga): cria a conta COM deposito inicial.
	// Em vez de fazer "saldo = depositoInicial", chama o metodo deposit,
	// assim a regra de deposito fica escrita em um lugar so.
	public Account(int numero, String titular, double depositoInicial) {
		this.numero = numero;
		this.titular = titular;
		deposit(depositoInicial);
	}

	// Get do numero. Nao existe set: depois de criada, a conta nao muda de numero.
	public int getNumber() {
		return numero;
	}

	// Get e set do titular: o nome do titular pode ser lido e alterado.
	public String getHolder() {
		return titular;
	}

	public void setHolder(String titular) {
		this.titular = titular;
	}

	// Get do saldo. Nao existe set: o saldo so muda por deposito ou saque.
	public double getBalance() {
		return saldo;
	}

	// Deposito: soma o valor ao saldo.
	public void deposit(double valor) {
		saldo += valor;
	}

	// Saque: tira o valor do saldo e cobra uma taxa de 5.00.
	public void withdraw(double valor) {
		saldo -= valor + 5.0;
	}


	// Monta um texto com os dados da conta para ser mostrado na tela.
	// String.format("%.2f", saldo) mostra o saldo com 2 casas decimais.
	public String toString() {
		return "Conta " +
				"numero=" + numero
				+ ", titular=" + titular
				+ ", saldo=" + String.format("%.2f", saldo) ;
	}





}
