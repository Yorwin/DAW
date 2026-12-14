package AgendaDeContactos;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Contacto contactoAna = new Contacto("Ana", 600111222);
		Contacto contactoLuis = new Contacto("Luis", 600333444);
		Contacto contactoMaria = new Contacto("Maria", 600555666);

		ArrayList<Contacto> agendaDeContactos = new ArrayList<>();
		agendaDeContactos.add(contactoAna);
		agendaDeContactos.add(contactoLuis);
		agendaDeContactos.add(contactoMaria);

		System.out.println("Contactos");
		for (Contacto item : agendaDeContactos) {
			System.out.printf("%s - %d \n", item.getNombre(), item.getTelefono());
		}

		Scanner teclado = new Scanner(System.in);

		System.out.printf("Nombre a buscar: ");
		String nombreABuscar = teclado.next();
		buscarContacto(agendaDeContactos, nombreABuscar);
		teclado.close();

	}

	public static void buscarContacto(ArrayList<Contacto> agenda, String nombre) {
		for (Contacto item : agenda) {
			if (item.getNombre().equalsIgnoreCase(nombre)) {
				System.out.println("Contacto encontrado: " + item.getNombre() + " - " + item.getTelefono());
				return;
			}
		}

		System.out.println("No se ha encontrado el contacto indicado");
	}
}
