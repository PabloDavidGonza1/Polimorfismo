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

//Comentarios-_-_-_

/*
En estos ejercicios usé herencia creando clases hijas que vienen de una clase base. 
También sobrescribí métodos para que cada clase hiciera algo diferente. 
Usé polimorfismo al crear objetos de las clases hijas pero usando el tipo de la clase padre. 
Las pruebas las hice en el main ejecutando los métodos para ver que todo funcionara bien.
*/

/*
Sobrescribí los siguientes métodos en cada ejercicio:
- hacerSonido() en Perro
- area() en Rectangulo
- resumen() en Vendedor
- depositar() en CuentaAhorro
- moverse() en Avion

En todos los casos usé @Override para cambiar el comportamiento del método original de la clase padre.
*/

/*
Los casos de prueba los hice en el main creando objetos de las clases hijas 
pero usando referencias de tipo de la clase padre (polimorfismo). 

Luego llamé a los métodos para verificar que se ejecutara la versión sobrescrita. 
Por ejemplo: crear un Perro como Animal o un Avion como Transporte y ver que el método cambiado funcionara correctamente.
*/
