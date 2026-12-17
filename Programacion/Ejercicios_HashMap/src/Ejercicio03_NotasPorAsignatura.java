import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio03_NotasPorAsignatura {

	public static void main(String[] args) {
		/*
		 * Crea un HashMap que almacene el nombre de cada asignatura como clave y su
		 * nota como valor. Añade al menos tres asignaturas. Pide una asignatura y una
		 * nueva nota para actualizarla; si la asignatura no existe, muestra un mensaje.
		 * Después, muestra las asignaturas ordenadas por nombre y calcula la nota
		 * media.
		 */

		HashMap<String, Double> asignaturas = new HashMap<>();

		asignaturas.put("Programacion", 7.5);
		asignaturas.put("Base de datos", 8.0);
		asignaturas.put("Lenguaje de marcas", 9.0);

		try (Scanner teclado = new Scanner(System.in)) {
			System.out.println("Indicame una asignatura y una nota para ponerle");
			System.out.printf("Asignatura: ");
			String asignatura = teclado.next();

			if (asignaturas.containsKey(asignatura)) {
				System.out.printf("Nota: ");
				double nota = teclado.nextDouble();
				asignaturas.put(asignatura, nota);
			} else {
				System.out.println("La asignatura indicada no existe");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("Asignaturas");
		asignaturas.entrySet().stream().sorted((o1, o2) -> Double.compare(o1.getValue(), o2.getValue()))
				.forEach(e -> System.out.println("- " + e.getKey() + ": " + e.getValue()));

		/*
		 * También podría hacerse usando un método estatico ya incluido en Entry.
		 * asignaturas.entrySet().stream().sorted(Entry.comparingByValue()) .forEach(e
		 * -> System.out.println("- " + e.getKey() + ": " + e.getValue()));
		 */

		double media = asignaturas.values().stream().mapToDouble(value -> value.doubleValue()).average().getAsDouble();
		System.out.printf("Nota media %.2f", media);
	}

}
