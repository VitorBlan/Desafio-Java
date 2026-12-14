package entities;

public class Account {

	private int numero;
	private String titular;
	private double saldo;

	public Account(int numero, String titular) {
		this.numero = numero;
		this.titular = titular;
	}

	public Account(int numero, String titular, double depositoInicial) {
		this.numero = numero;
		this.titular = titular;
		deposit(depositoInicial);
	}

	public int getNumber() {
		return numero;
	}

	public String getHolder() {
		return titular;
	}

	public void setHolder(String titular) {
		this.titular = titular;
	}

	public double getBalance() {
		return saldo;
	}

	public void deposit(double valor) {
		saldo += valor;
	}

	public void withdraw(double valor) {
		saldo -= valor + 5.0;
	}


	public String toString() {
		return "Conta " +
				"numero=" + numero
				+ ", titular=" + titular
				+ ", saldo=" + String.format("%.2f", saldo) ;
	}





}
