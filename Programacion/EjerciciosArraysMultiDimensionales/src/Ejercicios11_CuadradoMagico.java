import java.util.Arrays;

public class Ejercicios11_CuadradoMagico {

	public static void main(String[] args) {
		/*
		 * Crea una aplicacion que permita al sistema generar una matriz 4x4 con numeros
		 * aleatorios Dicha matriz tendrá que ser magica los valores de cada columna,
		 * fila y matriz suman el mismo numero En caso de ser magico el cuadrado, se
		 * mostrará en pantalla, en caso de no serlo, el sistema deberá volvar a generar
		 * otro cuadrado
		 */

		int[][] matrizCuadrado = new int[4][4];
		boolean esCuadradoMagico = false;

		do {
			System.out.println("Intentando calcular cuadrado");

			for (int i = 0; i < matrizCuadrado.length; i++) {
				for (int j = 0; j < matrizCuadrado[i].length; j++) {
					int numeroRandom = (int) (Math.random() * 5);
					matrizCuadrado[i][j] = numeroRandom;
				}
			}

			esCuadradoMagico = esMagico(matrizCuadrado);
		} while (!esCuadradoMagico);

		System.out.println("Hemos obtenido el Cuadrado Mágico");
		for (int i = 0; i < matrizCuadrado.length; i++) {
			System.out.println(Arrays.toString(matrizCuadrado[i]));
		}
	}

	public static boolean esMagico(int[][] matriz) {

		// Comprobar y sumar filas.

		int[] filas = new int[4];

		for (int i = 0; i < matriz.length; i++) {
			int suma = 0;

			for (int j = 0; j < matriz[i].length; j++) {
				suma += matriz[i][j];
			}

			filas[i] = suma;
		}

		// Verificar ¿Todas las filas son iguales?
		for (int i = 1; i < filas.length; i++) {
			if (filas[i - 1] != filas[i]) {
				return false;
			}
		}

		// Comprobar y sumar Columnas.

		int[] columnas = new int[4];

		for (int i = 0; i < matriz.length; i++) {
			int suma = 0;
			for (int j = 0; j < matriz[i].length; j++) {
				suma += matriz[j][i];
			}
			columnas[i] = suma;
		}

		// Verificar ¿Todas las columnas son iguales?
		for (int i = 1; i < columnas.length; i++) {
			if (columnas[i - 1] != columnas[i]) {
				return false;
			}
		}

		// Comprobar y Sumar Diagonal.

		int[] diagonales = new int[] { 0, 0 };

		// Diagonal Derecha.
		for (int i = 0; i < matriz.length; i++) {
			diagonales[0] += matriz[i][i];
		}

		// Diagonal Izquierda.
		for (int i = 0; i < matriz.length; i++) {
			diagonales[1] += matriz[i][matriz.length - 1 - i];
		}

		// Verificar ¿Ambas diagonales son iguales?
		for (int i = 1; i < diagonales.length; i++) {
			if (diagonales[i - 1] != diagonales[i]) {
				return false;
			}
		}

		return filas[0] == columnas[0] && columnas[0] == diagonales[0];
	}
}
