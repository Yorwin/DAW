package GestionDeEstudiantes;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	private static final Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		/*
		 * Crea una clase Estudiante con los atributos nombre y nota. Desarrolla un
		 * programa con un ArrayList de estudiantes y un menú que se repita hasta elegir
		 * salir:
		 * 
		 * 1. Añadir estudiante, pidiendo su nombre y nota. 2. Mostrar todos los
		 * estudiantes. 3. Buscar un estudiante por nombre y modificar su nota. 4.
		 * Mostrar la nota media y cuántos estudiantes han aprobado (nota mayor o igual
		 * a 5). 5. Salir.
		 * 
		 * La nota debe estar entre 0 y 10. Si la lista está vacía o no se encuentra el
		 * estudiante, muestra un mensaje apropiado.
		 */

		ArrayList<Estudiante> estudiantes = new ArrayList<>();

		int opcion;

		// Opciones Menú.
		System.out.println("1. Añadir estudiante");
		System.out.println("2. Mostrar estudiantes");
		System.out.println("3. Modificar nota");
		System.out.println("4. Mostrar estadísticas");

		do {
			opcion = leerOpcion("Elige una opción: ", 1, 5);

			switch (opcion) {
			case 1 -> {
				String nombre = leerTexto("Nombre: ");
				double nota = leerDouble("Nota: ");
				Estudiante estudiante = new Estudiante(nombre, nota);
				estudiantes.add(estudiante);
				System.out.println("Estudiante añadido");
			}
			case 2 -> {
				if (estudiantes.size() > 0) {
					System.out.println("Los estudiantes inscritos son: ");
					for (Estudiante item : estudiantes) {
						System.out.println("- " + item.getNombre() + " - " + item.getNota());
					}
				} else {
					System.out.println("No hay estudiantes inscritos");
				}
			}
			case 3 -> {
				String nombreEstudiante = leerTexto("Indica el estudiante cuya nota quieres modificar: ");

				// Localizar estudiante.
				boolean estudianteLocalizado = false;

				for (Estudiante item : estudiantes) {
					if (nombreEstudiante.equalsIgnoreCase(item.getNombre())) {
						double nota = leerDouble("Indica la nota que quieres ponerle a este estudiante: ");
						item.setNota(nota);
						estudianteLocalizado = true;
						System.out.println("Nota modificada sin inconvenientes.");
					}
				}

				if (!estudianteLocalizado) {
					System.out.println("No hay ningún nombre que coincida con el nombre indicado");
				}
			}
			case 4 -> {
				if (estudiantes.size() > 0) {
					double totalNotas = 0;
					int aprobados = 0;

					for (Estudiante item : estudiantes) {
						totalNotas += item.getNota();

						if (item.getNota() > 5)
							aprobados++;
					}

					double media = totalNotas / estudiantes.size();
					System.out.println("La nota media de los estudiantes es de: " + media);
					System.out.println("Hay un total de " + aprobados + " aprobados");
				} else {
					System.out.println("No hay estudiantes inscritos");
				}
			}
			}

		} while (opcion != 5);

		teclado.close();
		System.out.println("Programa finalizado");
	}

	static String leerTexto(String mensaje) {
		while (true) {
			System.out.printf(mensaje);
			String cadena = teclado.nextLine().trim();

			if (!cadena.isEmpty())
				return cadena;
			System.out.println("El texto no puede estar vacío");
		}
	}

	static double leerDouble(String mensaje) {
		while (true) {
			System.out.printf(mensaje);
			String cadena = teclado.nextLine().trim().replace(",", ".");
			try {
				return Double.parseDouble(cadena);
			} catch (NumberFormatException e) {
				System.out.println("Número no válido. Ejemplo: 12.5 o 12,5");
			}
		}
	}

	static int leerOpcion(String mensaje, int min, int max) {
		while (true) {
			System.out.printf(mensaje);
			String cadena = teclado.nextLine().trim();

			try {
				int opcion = Integer.parseInt(cadena);
				if (opcion >= min && opcion <= max)
					return opcion;
				System.out.println("Opción fuera de rango (" + min + " - " + max + ").");
			} catch (NumberFormatException e) {
				System.out.println("Introduce un número entero");
			}
		}
	}
}
