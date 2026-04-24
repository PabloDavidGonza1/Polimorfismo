package Ejercicio8;

public class Producto {
	protected String nombre;
	protected double precio;
	
	
	public Producto(String nombre, double precio) {
		super();
		this.nombre = nombre;
		this.precio = precio;
	}


	public void mostrarDescripcion() {
		System.out.println("Nombre del producto: " + nombre);
		System.out.println("Precio del producto: " + precio);
	}
}
