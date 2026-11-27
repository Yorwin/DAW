import java.util.Arrays;

public class Ejercicio07_TransponerUnaMatriz {

	public static void main(String[] args) {
		/*
		 * Crea un programa que defina una matriz de 3x4. Usa bucles for anidados para
		 * crear una nueva matriz transpuesta (4x3) donde las filas se convierten en
		 * columnas. Muestra ambas matrices.
		 */

		int[][] matrizNumeros = new int[3][4];

		System.out.println("Matriz Original 3x4");
		for (int i = 0; i < matrizNumeros.length; i++) {
			for (int j = 0; j < matrizNumeros[i].length; j++) {
				int numerosRandom = (int) (Math.random() * 20) + 1;
				matrizNumeros[i][j] = numerosRandom;
				System.out.printf("%d ", matrizNumeros[i][j]);
			}
			System.out.println();
		}

		// Espacio
		System.out.println();

		System.out.println("Matriz Transpuesta (4x3)");

		int[][] matrizNumerosTranspuestos = new int[4][3];

		for (int i = 0; i < matrizNumeros.length; i++) {
			for (int j = 0; j < matrizNumeros[i].length; j++) {
				matrizNumerosTranspuestos[j][i] = matrizNumeros[i][j];
			}
		}

		for (int i = 0; i < matrizNumerosTranspuestos.length; i++) {
			Arrays.stream(matrizNumerosTranspuestos[i]).forEach(e -> System.out.printf("%d ", e));
			System.out.println();
		}
	}

}
