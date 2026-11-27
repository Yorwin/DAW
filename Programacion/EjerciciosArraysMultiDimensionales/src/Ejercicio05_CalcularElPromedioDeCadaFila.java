
public class Ejercicio05_CalcularElPromedioDeCadaFila {

	public static void main(String[] args) {
		/*
		 * Desarrolla un programa que defina una matriz de 4x3 con números decimales.
		 * Usa bucles for anidados para calcular y mostrar el promedio de cada fila de
		 * la matriz.
		 */

		double[][] matrizNumeros = new double[4][3];

		System.out.println("Matriz: ");
		for (int i = 0; i < matrizNumeros.length; i++) {
			for (int j = 0; j < matrizNumeros[i].length; j++) {
				double numeroRandom = (Math.random() * 10) + 1;
				matrizNumeros[i][j] = numeroRandom;
				System.out.printf("%.2f ", numeroRandom);
			}
			System.out.printf("\n");
		}

		System.out.println();

		double suma = 0.0;

		for (int i = 0; i < matrizNumeros.length; i++) {
			System.out.printf("Promedio de la fila %d: ", i);
			for (int j = 0; j < matrizNumeros[i].length; j++) {
				suma += matrizNumeros[i][j];
			}

			double promedio = suma / matrizNumeros[i].length;
			System.out.printf("%.2f", promedio);
			System.out.printf("\n");
			suma = 0.0;
		}
	}

}
