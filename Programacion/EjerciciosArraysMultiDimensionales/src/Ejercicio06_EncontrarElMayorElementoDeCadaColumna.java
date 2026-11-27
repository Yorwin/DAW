
public class Ejercicio06_EncontrarElMayorElementoDeCadaColumna {

	public static void main(String[] args) {
		/*
		 * Escribe un programa que cree una matriz de 3x4 con números. Usa bucles for
		 * para encontrar el número mayor de cada columna y muestra los resultados.
		 */

		int[][] matrizNumeros = new int[3][4];

		System.out.println("Matriz: ");
		for (int i = 0; i < matrizNumeros.length; i++) {
			for (int j = 0; j < matrizNumeros[i].length; j++) {
				int numeroRandom = (int) (Math.random() * 50) + 1;
				matrizNumeros[i][j] = numeroRandom;
				System.out.printf("%d ", matrizNumeros[i][j]);
			}
			System.out.printf("\n");
		}

		// Encontrar el mayor.
		System.out.println();
		int mayor = 0;

		for (int i = 0; i < matrizNumeros[0].length; i++) {
			for (int j = 0; j < matrizNumeros.length; j++) {
				mayor = mayor > matrizNumeros[j][i] ? mayor : matrizNumeros[j][i];
			}

			System.out.println("Mayor de columna " + mayor);
			mayor = 0;
		}
	}

}
