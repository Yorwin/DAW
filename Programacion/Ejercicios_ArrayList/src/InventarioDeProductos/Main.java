package InventarioDeProductos;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		/*
		 * Crea una clase Producto con los atributos nombre, precio y cantidad. Guarda
		 * varios productos en un ArrayList. Recorre la lista para mostrar cada
		 * producto, calcular el valor de su stock (precio × cantidad) y calcular el
		 * valor total del inventario. Muestra también los productos con cantidad
		 * inferior a 5.
		 */

		Producto cuaderno = new Producto("Cuaderno", 2.0, 10);
		Producto boligrafo = new Producto("Boligrafo", 1.5, 3);
		Producto mochila = new Producto("Mochila", 25.0, 2);

		ArrayList<Producto> inventarioProductos = new ArrayList<>();
		inventarioProductos.add(cuaderno);
		inventarioProductos.add(boligrafo);
		inventarioProductos.add(mochila);

		double totalInventario = 0;

		System.out.println("Inventario: ");
		for (Producto item : inventarioProductos) {
			double totalProducto = item.getPrecio() * item.getCantidad();
			System.out.printf("%s - %.2f€ - Cantidad %d - Valor: %.2f€\n", item.getNombre(), item.getPrecio(),
					item.getCantidad(), totalProducto);
			totalInventario += totalProducto;
		}

		System.out.printf("\n");
		System.out.println("Valor total del inventario: " + totalInventario + "€");

		System.out.printf("Productos con menos de 5 unidades: ");
		int numeroProductos = 0;

		for (int i = 0; i < inventarioProductos.size(); i++) {
			if (inventarioProductos.get(i).getCantidad() < 5) {
				if (numeroProductos == 0) {
					System.out.printf("%s", inventarioProductos.get(i).getNombre());
				} else {
					System.out.printf(", %s", inventarioProductos.get(i).getNombre());
				}

				numeroProductos++;
			}
		}
	}

}
