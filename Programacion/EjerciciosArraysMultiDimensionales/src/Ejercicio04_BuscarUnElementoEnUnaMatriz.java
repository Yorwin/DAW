import java.util.Scanner;

public class Ejercicio04_BuscarUnElementoEnUnaMatriz {

	public static void main(String[] args) {
		/*
		 * Crea un programa con una matriz de 3x5 con números. Pide al usuario un número
		 * a buscar y usa bucles for anidados para encontrarlo. Si existe, muestra su
		 * posición (fila y columna). Si no existe, indica que no se encontró.
		 */

		int[][] matrizNumeros = new int[3][5];

		System.out.println("Matriz: ");
		for (int i = 0; i < matrizNumeros.length; i++) {
			for (int j = 0; j < matrizNumeros[i].length; j++) {
				int numeroRandom = (int) (Math.random() * 100) + 1;
				matrizNumeros[i][j] = numeroRandom;
				System.out.printf("%d ", numeroRandom);
			}
			System.out.printf("\n");
		}

		Scanner teclado = new Scanner(System.in);

		System.out.println("Introduce el número a buscar: ");
		int numero = teclado.nextInt();
		teclado.close();

		String posicion = encontrarPosicion(matrizNumeros, numero);

		if (posicion != null) {
			System.out.printf("El número %d se encuentra en la posición %s", numero, posicion);
		} else {
			System.out.println("El número indicado no existe en esta matriz");
		}
	}

	public static String encontrarPosicion(int[][] matriz, int numero) {

		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				if (matriz[i][j] == numero) {
					return String.format("[%d][%d]", i, j);
				}
			}
		}

		return null;
	}
}
