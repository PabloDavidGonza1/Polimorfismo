package Ejercicio4;

public class Cuenta {
	
	protected double saldo;

	public Cuenta(double saldo) {
		super();
		this.saldo = saldo;
	}
	
	 public double getSaldo() {
		return saldo;
	}


	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}


	 public void depositar(double monto) {
	        saldo += monto;
	        System.out.println("Depósito realizado: Q" + monto);
	        System.out.println("Saldo actual: Q" + saldo);
	    }
}
