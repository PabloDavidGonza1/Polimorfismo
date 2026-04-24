package Ejercicio6;

public class Estudiante extends Persona {
	protected String Carne;
	protected String Carrera;
	
	public Estudiante(String carne, String carrera) {
		super();
		Carne = carne;
		Carrera = carrera;
	}

	@Override
	public void presentarse() {
		System.out.println("Hola mucho Gusto Mi carné es: " + Carne + "\n Estudio " + Carrera );
	}
	
	
}
