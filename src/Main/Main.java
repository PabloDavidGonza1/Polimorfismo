package Main;

import Ejercicio1.Perro;
import Ejercicio2.Figura;
import Ejercicio1.Animal;
import Ejercicio2.rectangulo;
import Ejercicio3.Empleado;
import Ejercicio3.Vendedor;

public class Main {

	public static void main(String[] args) {
		//Ejercicio1();
		//Ejercicio2();
		Ejercicio3();
	}
	
	
	public static void Ejercicio1() {
		
		Animal miAnimal = new Perro();
		
		miAnimal.HacerSonido();
		
	}
	
	public static void Ejercicio2() {
		
		Figura figura = new rectangulo(5, 3);
		System.out.println("El área del rectángulo es: " + figura.Area());
		
	}
	
	public static void Ejercicio3() {
		Empleado emp = new Vendedor("Pablo gonzalez", 1500.50);
		
		 emp.resumen();
		
		
	}
	public static void Ejercicio4() {
		
	}
	public static void Ejercicio5() {
	
	}
	public static void Ejercicio6() {
	
	}
	public static void Ejercicio7() {
	
	}
	public static void Ejercicio8() {
	
	}
	public static void Ejercicio9() {
	
	}
	public static void Ejercicio10() {
		
	}



}
