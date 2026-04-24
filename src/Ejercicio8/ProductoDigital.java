package Ejercicio8;

public class ProductoDigital extends Producto{

	protected String duracion;

	public ProductoDigital(String nombre, double precio, String duracion) {
		super(nombre, precio);
		this.duracion = duracion;
	}

	@Override
	public void mostrarDescripcion() {
		System.out.println("Nombre del producto: " + nombre);
		System.out.println("Precio del producto: " + precio);
		System.out.println("tiempo de duracion: " + duracion);
	}
	
	
}
