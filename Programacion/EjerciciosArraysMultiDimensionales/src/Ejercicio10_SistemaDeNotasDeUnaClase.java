import java.util.Scanner;

public class Ejercicio10_SistemaDeNotasDeUnaClase {

	public static void main(String[] args) {
		/*
		 * Desarrolla un programa que pida al usuario cuántos estudiantes y cuántas
		 * asignaturas hay. Crea una matriz para almacenar las notas (estudiantes x
		 * asignaturas). Usa bucles for anidados para rellenar la matriz con las notas.
		 * Luego:
		 * 
		 * 1. Muestra todas las notas en formato de tabla 2. Calcula y muestra el
		 * promedio de cada estudiante 3. Calcula y muestra el promedio de cada
		 * asignatura 4. Encuentra la nota más alta de toda la clase y su posición
		 */

		Scanner teclado = new Scanner(System.in);

		System.out.printf("Cuántos estudiantes hay?: ");
		int cantidadEstudiantes = teclado.nextInt();

		System.out.printf("Cuántas asignaturas hay?: ");
		int cantidadAsignaturas = teclado.nextInt();
		System.out.println();

		double[][] notas = new double[cantidadEstudiantes][cantidadAsignaturas];

		for (int i = 0; i < notas.length; i++) {
			for (int j = 0; j < notas[i].length; j++) {
				System.out.printf("Introduce nota de estudiante %d, asignatura %d: ", (i + 1), (j + 1));
				notas[i][j] = teclado.nextDouble();
			}
		}

		teclado.close();

		System.out.println();

		// Tablas de Notas.
		System.out.println("--- TABLA DE NOTAS ---");

		int filasTabla = cantidadEstudiantes + 1;
		int columnasTabla = cantidadAsignaturas + 1;

		String[][] tabla = new String[filasTabla][columnasTabla];

		for (int i = 0; i < tabla.length; i++) {
			for (int j = 0; j < tabla[i].length; j++) {

				if (i == 0 && j == 0) {
					// Header Horizontal.
					tabla[i][j] = " ";
				} else if (i == 0) {
					// Header Horizontal.
					tabla[i][j] = String.format("Asig%d", j);
				} else if (i != 0 && j == 0) {
					// Header Vertical.
					tabla[i][j] = String.format("Est %d", i);
				} else {
					// Notes.
					tabla[i][j] = String.valueOf(notas[i - 1][j - 1]);
				}
			}
		}

		for (int i = 0; i < tabla.length; i++) {
			for (int j = 0; j < tabla[i].length; j++) {
				System.out.printf("%-10s", tabla[i][j]);
			}
			System.out.println();
		}

		// Promedio por estudiante.
		System.out.println();
		System.out.println("--- PROMEDIOS POR ESTUDIANTE ---");

		double suma = 0.0;

		for (int i = 0; i < notas.length; i++) {
			for (int j = 0; j < notas[i].length; j++) {
				suma += notas[i][j];
			}

			double promedio = suma / notas[i].length;
			System.out.printf("Estudiante %d: %.2f", (i + 1), promedio);
			System.out.printf("\n");
			suma = 0.0;
		}

		// Promedio por asignatura.

		System.out.println();
		System.out.println("--- PROMEDIOS POR ASIGNATURA ---");

		double sumaAsignatura = 0.0;

		for (int i = 0; i < notas[0].length; i++) {
			for (int j = 0; j < notas.length; j++) {
				sumaAsignatura += notas[j][i];
			}

			double promedio = sumaAsignatura / notas.length;
			System.out.printf("Asignatura %d: %.2f \n", (i + 1), promedio);
			sumaAsignatura = 0.0;
		}

		// Promedio por asignatura.

		System.out.println();
		System.out.println("--- NOTA MÁS ALTA ---");

		double notaMasAlta = 0.0;

		for (int i = 0; i < notas.length; i++) {
			for (int j = 0; j < notas[i].length; j++) {
				notaMasAlta = notaMasAlta > notas[i][j] ? notaMasAlta : notas[i][j];
			}
		}

		System.out.printf("La nota más alta es %.2f %s", notaMasAlta, encontrarPosicion(notas, notaMasAlta));
	}

	public static String encontrarPosicion(double[][] matriz, double numero) {

		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				if (matriz[i][j] == numero) {
					return String.format("[Estudiante %d, Asignatura %d]", (i + 1), (j + 1));
				}
			}
		}

		return null;
	}
}
