package Productos;

import java.util.HashMap;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Producto cartonLeche = new Producto("P20", "Carton de Leche", 2.50);
		Producto pasta = new Producto("P21", "Pasta", 1.50);
		Producto pastel = new Producto("P22", "Pastel Red Velvet", 6.50);

		HashMap<String, Producto> galeriaProductos = new HashMap<>();
		galeriaProductos.put(cartonLeche.getCodigo(), cartonLeche);
		galeriaProductos.put(pastel.getCodigo(), pastel);
		galeriaProductos.put(pasta.getCodigo(), pasta);

		try (Scanner teclado = new Scanner(System.in)) {
			System.out.println("Indica el código de un producto para localizarlo");
			String codigoUsuario = teclado.next().toUpperCase().trim();

			if (galeriaProductos.containsKey(codigoUsuario)) {
				Producto productoEncontrado = galeriaProductos.get(codigoUsuario);
				System.out.println("Producto encontrado: ");
				System.out.printf("Código: %s \nNombre: %s \nPrecio: %.2f€", productoEncontrado.getCodigo(),
						productoEncontrado.getNombre(), productoEncontrado.getPrecio());
			} else {
				System.out.println("Con el código indicado no se ha encontrado ningún producto");
			}
		}
	}

}
