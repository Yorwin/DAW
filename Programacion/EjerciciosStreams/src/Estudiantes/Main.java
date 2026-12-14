package Estudiantes;

import java.util.ArrayList;
import java.util.Comparator;

public class Main {

	public static void main(String[] args) {
		/*
		 * Crea una clase Estudiante con los atributos nombre (String) y nota (double).
		 * Guarda en una lista a Ana (8.0), Luis (4.5), María (9.0) y Carlos (6.5).
		 * Usando Streams, calcula y muestra:
		 * 
		 * 1. El número de estudiantes aprobados (nota mayor o igual a 5). 2. La nota
		 * media de la clase. 3. El nombre y la nota del estudiante con la nota más
		 * alta.
		 * 
		 * Si la lista está vacía, muestra un mensaje apropiado en lugar de calcular la
		 * media o buscar la nota más alta.
		 */

		ArrayList<Estudiante> listaEstudiantes = new ArrayList<Estudiante>();

		Estudiante ana = new Estudiante("Ana", 8.0);
		Estudiante luis = new Estudiante("Luis", 4.5);
		Estudiante maria = new Estudiante("María", 9.0);
		Estudiante carlos = new Estudiante("Carlos", 6.5);

		listaEstudiantes.add(ana);
		listaEstudiantes.add(luis);
		listaEstudiantes.add(maria);
		listaEstudiantes.add(carlos);

		int aprobados = (int) listaEstudiantes.stream().filter(e -> e.getNota() >= 5).count();
		System.out.println("Hay un total de " + aprobados + " alumnos aprobados");

		Runnable valorNoExiste = () -> System.out.println("No hay estudiantes");

		listaEstudiantes.stream().mapToDouble(e -> e.getNota()).average()
				.ifPresentOrElse(media -> System.out.println("La media de la clase es " + media), valorNoExiste);

		listaEstudiantes.stream().max(Comparator.comparingDouble(e -> e.getNota())).ifPresentOrElse(
				mejor -> System.out
						.println("El mejor estudiante es " + mejor.getNombre() + " con nota " + mejor.getNota()),
				valorNoExiste);

		/*
		 * .ifPresent( e -> System.out.println("El mejor estudiante es " + e.getNombre()
		 * + " con la nota " + e.getNota()));
		 */
	}

}
