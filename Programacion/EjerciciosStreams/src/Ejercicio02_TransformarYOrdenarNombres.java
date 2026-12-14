import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Ejercicio02_TransformarYOrdenarNombres {

	public static void main(String[] args) {
		/*
		 * Crea una lista con los nombres "ana", "carlos", "maria", "luis" y "elena".
		 * Utiliza un Stream para seleccionar los nombres de más de cuatro letras,
		 * convertirlos a mayúsculas y mostrarlos ordenados alfabéticamente.
		 */

		ArrayList<String> listaNombres = new ArrayList<String>();
		listaNombres.add("Ana");
		listaNombres.add("Carlos");
		listaNombres.add("Maria");
		listaNombres.add("Luis");
		listaNombres.add("Elena");

		List<String> nombres = listaNombres.stream().filter(e -> e.length() > 4).map(e -> e.toUpperCase()).sorted()
				.collect(Collectors.toList());

		System.out.println(nombres);
	}

}
