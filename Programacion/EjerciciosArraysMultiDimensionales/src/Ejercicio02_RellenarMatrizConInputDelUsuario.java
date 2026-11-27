import java.util.Scanner;

public class Ejercicio02_RellenarMatrizConInputDelUsuario {

	public static void main(String[] args) {
		/*
		 * Desarrolla un programa que cree una matriz de 2x4. Usa bucles for anidados
		 * para pedir al usuario que introduzca 8 números y los almacene en la matriz.
		 * Al final, muestra la matriz completa.
		 */

		Scanner teclado = new Scanner(System.in);

		int[][] matrizNumero = new int[2][4];

		for (int i = 0; i < matrizNumero.length; i++) {
			for (int j = 0; j < matrizNumero[i].length; j++) {
				System.out.printf("Introduce el valor para posición [%d][%d]: ", i, j);
				int numero = teclado.nextInt();
				matrizNumero[i][j] = numero;
			}
		}

		teclado.close();

		System.out.println("Matriz resultante");
		for (int i = 0; i < matrizNumero.length; i++) {
			for (int j = 0; j < matrizNumero[i].length; j++) {
				System.out.printf("%d ", matrizNumero[i][j]);
			}
			System.out.printf("\n");
		}
	}

}
