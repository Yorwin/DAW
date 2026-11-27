
public class Ejercicio03_SumarTodosLosElementosDeUnaMatriz {

	public static void main(String[] args) {
		/*
		 * Escribe un programa que defina una matriz de 4x4 con números. Usa bucles for
		 * anidados para recorrer la matriz y calcular la suma de todos sus elementos.
		 * Muestra el resultado.
		 */

		int[][] matrizNumeros = new int[4][4];

		System.out.println("Matriz: ");
		for (int i = 0; i < matrizNumeros.length; i++) {
			for (int j = 0; j < matrizNumeros[i].length; j++) {
				int numeroRandom = (int) (Math.random() * 20) + 1;
				matrizNumeros[i][j] = numeroRandom;
				System.out.printf("%d ", numeroRandom);
			}
			System.out.printf("\n");
		}

		int suma = 0;

		for (int i = 0; i < matrizNumeros.length; i++) {
			for (int j = 0; j < matrizNumeros[i].length; j++) {
				suma += matrizNumeros[i][j];
			}
		}

		System.out.printf("Suma total de elementos %d", suma);
	}

}
