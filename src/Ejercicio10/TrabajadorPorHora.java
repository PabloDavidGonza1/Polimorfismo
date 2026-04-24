package Ejercicio10;

public class TrabajadorPorHora extends Trabajador {
	protected int horasTrabajadas;
	protected double pagoPorHoras;
	
	public TrabajadorPorHora(int horasTrabajadas, double pagoPorHoras) {
		super();
		this.horasTrabajadas = horasTrabajadas;
		this.pagoPorHoras = pagoPorHoras;
	}

	@Override
	public double calcularPago() {
		return horasTrabajadas*pagoPorHoras;
	}
	
	
}
