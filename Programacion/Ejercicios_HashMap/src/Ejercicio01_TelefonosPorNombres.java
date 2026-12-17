import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio01_TelefonosPorNombres {

	public static void main(String[] args) {
		/*
		 * Crea un HashMap que relacione el nombre de una persona con su número de
		 * teléfono. Añade al menos tres contactos. Pide un nombre por consola y muestra
		 * su teléfono; si no existe, indica que no se ha encontrado.
		 */

		HashMap<String, Integer> agendaTelefonica = new HashMap<>();

		// Contactos.

		agendaTelefonica.put("Ana", 600111222);
		agendaTelefonica.put("Pedro", 612345984);
		agendaTelefonica.put("Daniel", 624345342);

		Scanner teclado = new Scanner(System.in);

		System.out.printf("Nombre a buscar: ");
		String nombreBuscar = teclado.next();

		if (agendaTelefonica.containsKey(nombreBuscar)) {
			System.out.println("Télefono de " + nombreBuscar + " " + agendaTelefonica.get(nombreBuscar));
		} else {
			System.out.println("No se ha encontrado el contacto de " + nombreBuscar);
		}

		teclado.close();
	}

}
