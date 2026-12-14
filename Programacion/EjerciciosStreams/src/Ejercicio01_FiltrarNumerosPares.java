import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Ejercicio01_FiltrarNumerosPares {

	public static void main(String[] args) {
		/*
		 * Crea un ArrayList con los números 3, 8, 12, 5, 7, 10 y 2. Utiliza un Stream
		 * para obtener los números pares y mostrarlos por consola en el mismo orden en
		 * el que aparecen en la lista.
		 */

		ArrayList<Integer> numeros = new ArrayList<Integer>();
		numeros.add(3);
		numeros.add(8);
		numeros.add(12);
		numeros.add(5);
		numeros.add(7);
		numeros.add(10);
		numeros.add(2);

		List<Integer> resultado = numeros.stream().filter(e -> e % 2 == 0).collect(Collectors.toList());
		System.out.println(resultado.toString());
	}

}
