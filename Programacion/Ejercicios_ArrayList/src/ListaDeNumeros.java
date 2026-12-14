import java.util.ArrayList;
import java.util.Scanner;

public class ListaDeNumeros {

	public static void main(String[] args) {
		/*
		 * Pide al usuario que introduzca cinco números enteros y guárdalos en un
		 * ArrayList. Recorre la lista para mostrar los números, calcular su suma y
		 * encontrar el mayor. Finalmente, pide un número para buscar e indica si está
		 * en la lista.
		 */

		Scanner teclado = new Scanner(System.in);
		ArrayList<Integer> numeros = new ArrayList<Integer>();

		for (int i = 0; i < 5; i++) {
			System.out.printf("Introduce el número %d:", i + 1);
			int numero = teclado.nextInt();
			numeros.add(numero);
		}

		int esMayor = 0;
		int suma = 0;

		for (int i = 0; i < numeros.size(); i++) {
			if (i == 0) {
				System.out.printf("Números: [%d,", numeros.get(i));
			} else if (i > 0 && i < numeros.size() - 1) {
				System.out.printf(" %d,", numeros.get(i));
			} else {
				System.out.printf(" %d]\n", numeros.get(i));
			}

			suma += numeros.get(i);
			esMayor = esMayor > numeros.get(i) ? esMayor : numeros.get(i);
		}

		System.out.println("Suma: " + suma);
		System.out.println("Número mayor: " + esMayor);

		System.out.printf("Número a buscar: ");
		int buscar = teclado.nextInt();
		teclado.close();
		buscarNumero(numeros, buscar);

	}

	public static void buscarNumero(ArrayList<Integer> array, int numeroABuscar) {
		for (int item : array) {
			if (item == numeroABuscar) {
				System.out.println("El número " + numeroABuscar + " está en la lista");
				return;
			}
		}

		System.out.println("El número " + numeroABuscar + "no está en la lista");
	}
}
