public class Ejercicio01_CrearYMostrarUnaMatriz {

	public static void main(String[] args) {
		/*
		 * Crea un programa que defina una matriz de 3x3 con números del 1 al 9. Usa
		 * bucles for anidados para mostrar la matriz en formato de tabla.
		 */

		int[][] numeros = new int[3][3];

		System.out.println("Matriz 3x3");

		for (int i = 0; i < numeros.length; i++) {
			for (int j = 0; j < numeros[i].length; j++) {
				int numeroRandom = (int) (Math.random() * 9) + 1;
				numeros[i][j] = numeroRandom;
				System.out.printf("%d ", numeros[i][j]);
			}
			System.out.printf("\n");
		}
	}

}
