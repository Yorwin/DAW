package gestionAlumnosPorMatricula;

import java.util.HashMap;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		HashMap<String, Alumno> listaAlumnos = new HashMap<>();

		Scanner teclado = new Scanner(System.in);

		int opcion;

		do {
			// Mostrar Opciones.
			System.out.println("1. Añadir Alumno");
			System.out.println("2. Buscar Alumno");
			System.out.println("3. Modificar Nota");
			System.out.println("4. Eliminar Alumno");
			System.out.println("5. Listar Alumnos");
			System.out.println("6. Salir");

			System.out.println("Selecciona una opción");
			opcion = teclado.nextInt();

			switch (opcion) {
			case 1 -> {
				System.out.println("Indica la matricula del alumno");
				String matricula;

				while (true) {
					matricula = teclado.next().toUpperCase().trim();
					if (listaAlumnos.containsKey(matricula)) {
						System.out.println("La matriculada indicada ya existe, intenta con una matricula distinta");
					} else {
						break;
					}
				}

				System.out.println("Indica el nombre del alumno");
				String nombre = teclado.next();
				System.out.println("Indica la nota del alumno, entre el 0 y el 10");

				double nota;

				while (true) {
					nota = teclado.nextDouble();

					if (nota >= 0 && nota <= 10) {
						break;
					} else {
						System.out.println("La nota indicada no es correcta, intenta nuevamente");
						System.out.println("Recuerda la nota debe ser un numero entre el 0 y el 10 inclusive");
					}
				}

				Alumno alumnoNuevo = new Alumno(matricula, nombre, nota);
				listaAlumnos.put(matricula, alumnoNuevo);
				System.out.println("Alumno añadido sin inconvenientes");
			}
			case 2 -> {
				System.out.println("Indicame la matricula del alumno que quieres buscar");
				String matricula = teclado.next().toUpperCase().trim();
				Alumno alumnoObtenido = null;
				if (listaAlumnos.containsKey(matricula)) {
					alumnoObtenido = listaAlumnos.get(matricula);
					System.out.printf("Alumno encontrado: \nMatricula: %s \nNombre: %s \nNota: %.2f \n",
							alumnoObtenido.getMatricula(), alumnoObtenido.getNombre(), alumnoObtenido.getNota());
				} else {
					System.out.println("No se ha encontrado ningún alumno vinculado a esa matricula");
				}
			}
			case 3 -> {
				System.out.println("Indicame la matricula del alumno cuya nota quieres modificar");
				String matricula = teclado.next().toUpperCase().trim();
				Alumno alumnoObtenido = null;
				if (listaAlumnos.containsKey(matricula)) {
					alumnoObtenido = listaAlumnos.get(matricula);
					System.out.printf("Alumno encontrado: \nMatricula: %s \nNombre: %s \nNota: %.2f \n",
							alumnoObtenido.getMatricula(), alumnoObtenido.getNombre(), alumnoObtenido.getNota());
					System.out.println("Indica la nueva nota que quieres colocarle");

					double notaNueva;

					while (true) {
						notaNueva = teclado.nextDouble();

						if (notaNueva >= 0 && notaNueva <= 10) {
							break;
						} else {
							System.out.println("La nota indicada no es correcta, intenta nuevamente");
							System.out.println("Recuerda la nota debe ser un numero entre el 0 y el 10 inclusive");
						}
					}

					alumnoObtenido.setNota(notaNueva);
					System.out.println("Nota modificada correctamente");
				} else {
					System.out.println("No se ha encontrado ningún alumno vinculado a esa matricula");
				}
			}
			case 4 -> {
				System.out.println("Indica la matricula del alumno que quieres eliminar");
				String matricula = teclado.next();

				if (listaAlumnos.remove(matricula) != null) {
					System.out.println("El alumno indicado ha sido eliminado");
				} else {
					System.out.println("No se ha encontrado ningún alumno con la matricula indicada");
				}
			}
			case 5 -> {
				for (Alumno item : listaAlumnos.values()) {
					item.mostrarAlumno();
				}
			}
			}

		} while (opcion != 6);

		teclado.close();
	}

}
