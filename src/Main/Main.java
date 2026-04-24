package Main;

import Ejercicio1.Perro;
import Ejercicio10.Trabajador;
import Ejercicio10.TrabajadorPorHora;
import Ejercicio2.Figura;
import Ejercicio1.Animal;
import Ejercicio2.rectangulo;
import Ejercicio3.Empleado;
import Ejercicio3.Vendedor;
import Ejercicio4.Cuenta;
import Ejercicio4.CuentaAhorro;
import Ejercicio5.Avion;
import Ejercicio5.Transporte;
import Ejercicio6.Estudiante;
import Ejercicio6.Persona;
import Ejercicio7.Motocicleta;
import Ejercicio7.Vehiculo;
import Ejercicio8.Producto;
import Ejercicio8.ProductoDigital;
import Ejericico9.Guitarra;
import Ejericico9.Instrumento;

public class Main {

	public static void main(String[] args) {
		//Ejercicio1();
		//Ejercicio2();
		//Ejercicio3();
		//Ejercicio4();
		//Ejercicio5();
		//Ejercicio6();
		//Ejercicio7();
		//Ejercicio8();
		//Ejercicio9();
		Ejercicio10();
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
		
		Cuenta cuenta = new CuentaAhorro(2000.00);
		
		cuenta.depositar(100.00);
		
	}
	public static void Ejercicio5() {
	
		Transporte t = new Avion();
		t.moverse();
	}
	public static void Ejercicio6() {
		
		Persona per = new Estudiante("0905-25-14306", "Ingenieria en sistemas");
		
		per.presentarse();
	
	}
	public static void Ejercicio7() {
	Vehiculo vehiculo = new Motocicleta();
	
	vehiculo.encender();
	}
	public static void Ejercicio8() {
		Producto p1 = new ProductoDigital("Licencia de office", 450.00, "1 año");
		
		p1.mostrarDescripcion();
	
	}
	public static void Ejercicio9() {
	Instrumento ins = new Guitarra();
	
	ins.tocar();
	}
	
	public static void Ejercicio10() {
		
		Trabajador t1 = new TrabajadorPorHora(8, 90.00);
		
		t1.calcularPago();
		
	}



}
