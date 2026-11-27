
public class Ejercicio09_TablaDeMultiplicarEnMatriz {

	public static void main(String[] args) {
		/*
		 * Escribe un programa que genere una matriz de 10x10 que represente las tablas
		 * de multiplicar del 1 al 10. Usa bucles for anidados para llenar la matriz
		 * donde cada elemento [i][j] contenga el resultado de (i+1) * (j+1). Muestra la
		 * matriz completa.
		 */

		int[][] matrizNumero = new int[10][10];

		System.out.println("Tabla de multiplicar (10x10)");
		for (int i = 0; i < matrizNumero.length; i++) {
			for (int j = 0; j < matrizNumero[i].length; j++) {
				matrizNumero[j][i] = (i + 1) * (j + 1);
			}
		}

		for (int i = 0; i < matrizNumero.length; i++) {
			for (int valor : matrizNumero[i]) {
				System.out.printf("%d ", valor);
			}
			System.out.println();
		}
	}

}
