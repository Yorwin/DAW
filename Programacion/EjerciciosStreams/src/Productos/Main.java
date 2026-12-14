package Productos;

import java.util.ArrayList;
import java.util.Comparator;

public class Main {

	public static void main(String[] args) {

		ArrayList<Producto> listaProductos = new ArrayList<>();

		Producto teclado = new Producto("Teclado", 45.0, true);
		Producto raton = new Producto("Ratón", 25.0, false);
		Producto monitor = new Producto("Monitor", 150.0, true);
		Producto Alfombrilla = new Producto("Alfombrilla", 10.0, true);

		listaProductos.add(teclado);
		listaProductos.add(raton);
		listaProductos.add(monitor);
		listaProductos.add(Alfombrilla);

		System.out.println("Productos Disponibles por menos de 100€");
		listaProductos.stream().filter(e -> e.getPrecio() < 100.0).sorted(new Comparator<Producto>() {
			@Override
			public int compare(Producto o1, Producto o2) {

				if (o1.getPrecio() > o2.getPrecio()) {
					return -1;
				} else if (o2.getPrecio() > o1.getPrecio()) {
					return 1;
				}

				return 0;
			}
		}).forEach(System.out::println);

	}

}
