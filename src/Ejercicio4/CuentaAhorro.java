package Ejercicio4;

public class CuentaAhorro extends Cuenta {

	public CuentaAhorro(double saldo) {
		super(saldo);
	}

	@Override
    public void depositar(double monto) {
        double interes = monto * 0.05; // 5% de interés
        setSaldo(getSaldo() + monto + interes);

        System.out.println("Depósito: Q" + monto);
        System.out.println("Interés ganado: Q" + interes);
        System.out.println("Saldo actual: Q" + saldo);
    }

	
}
