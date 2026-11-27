
public class Ejercicio08_ContarNumerosEImparesEnUnaMatriz {

	public static void main(String[] args) {
		int[][] matrizNumeros = new int[4][5];

		int numeroPar = 0;
		int numeroImpar = 0;

		System.out.println("Matriz: ");
		for (int i = 0; i < matrizNumeros.length; i++) {
			for (int j = 0; j < matrizNumeros[i].length; j++) {
				int numeroRandom = (int) (Math.random() * 50) + 1;
				matrizNumeros[i][j] = numeroRandom;
				System.out.printf("%d ", numeroRandom);

				numeroPar += matrizNumeros[i][j] % 2 == 0 ? 1 : 0;
				numeroImpar += matrizNumeros[i][j] % 2 != 0 ? 1 : 0;
			}

			System.out.println();
		}

		System.out.println();
		System.out.println("Números pares: " + numeroPar);
		System.out.println("Números impares: " + numeroImpar);

	}

}
