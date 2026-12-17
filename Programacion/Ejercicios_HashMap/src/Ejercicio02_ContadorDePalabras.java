import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Ejercicio02_ContadorDePalabras {

	public static void main(String[] args) {
		/*
		 * Pide al usuario una frase y utiliza un HashMap para contar cuántas veces
		 * aparece cada palabra. Ignora las diferencias entre mayúsculas y minúsculas.
		 * Para simplificar, considera que las palabras están separadas por espacios y
		 * que la frase no contiene signos de puntuación. Muestra las palabras ordenadas
		 * alfabéticamente con su número de apariciones.
		 */

		Scanner teclado = new Scanner(System.in);

		String frase = teclado.nextLine().toLowerCase();

		String[] fraseSegmentada = frase.split(" ");
		Arrays.sort(fraseSegmentada);

		TreeMap<String, Integer> contador = new TreeMap<>();

		// Usando métodos.

		/*
		 * for (int i = 0; i < fraseSegmentada.length; i++) {
		 * 
		 * if (!contador.containsKey(fraseSegmentada[i])) {
		 * contador.put(fraseSegmentada[i], 1); } else {
		 * contador.computeIfPresent(fraseSegmentada[i], (k, v) -> v + 1); }
		 * 
		 * }
		 */

		// Usando merge.

		for (int i = 0; i < fraseSegmentada.length; i++) {
			contador.merge(fraseSegmentada[i], 1, Integer::sum);
		}

		// El merge hace: mapa.merge(clave, valor, funcion);
		// clave: Elemento que queremos introducir o buscar.
		// valor: Valor inicial que se asignará si la clave no existe.
		// funcion: Operación que combina el valor existente con el nuevo.

		teclado.close();

		// Mostrar Resultados.

		System.out.println("Recuento de palabras");
		for (Map.Entry<String, Integer> item : contador.entrySet()) {
			System.out.println("- " + item.getKey() + ": " + item.getValue());
		}
	}

}
