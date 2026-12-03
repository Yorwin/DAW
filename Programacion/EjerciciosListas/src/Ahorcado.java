import java.util.ArrayList;
import java.util.Scanner;

public class Ahorcado {
	private final String[] palabras = new String[] { "Murcielago", "Ferrocarril", "Electricista", "Paraguas",
			"Chimenea", "Esternocleidomastoideo", "Bicicleta", "Zanahoria", "Cacahuete", "Jirafa" };

	private int vidas;
	private int intentos;
	private ArrayList<Character> letrasAdivinadas;
	private boolean partidaFinalizada;

	public Ahorcado() {
		vidas = 5;
		intentos = 0;
		letrasAdivinadas = new ArrayList<Character>();
		partidaFinalizada = false;
	}

	public void iniciarPartida() {
		int generadorIndice = (int) (Math.random() * 11);
		String palabraSeleccionada = palabras[generadorIndice];

		System.out.println("La palabra a adivinar tiene " + palabraSeleccionada.length() + " letras");

		llenarEspaciosPalabra(palabraSeleccionada);

		Scanner teclado = new Scanner(System.in);

		do {
			System.out.printf("Indique la letra nro. %d ", (1 + intentos));
			letrasAdivinadas.stream().forEach(e -> System.out.printf("%s", e));
			System.out.printf(" ");
			char letra = teclado.next().charAt(0);
			comprobarYActualizarCoincidencias(letra, palabraSeleccionada);
			comprobarResultado();
			intentos++;
		} while (!partidaFinalizada);

		System.out.println("La palabra era " + palabraSeleccionada);

		teclado.close();
		reset();
	}

	private void llenarEspaciosPalabra(String palabra) {
		for (int i = 0; i < palabra.length(); i++) {
			letrasAdivinadas.add('-');
		}
	}

	private void comprobarYActualizarCoincidencias(char letra, String palabra) {

		boolean encontradaCoincidencia = false;
		;

		for (int i = 0; i < palabra.length(); i++) {
			if (palabra.toLowerCase().charAt(i) == letra) {
				letrasAdivinadas.set(i, letra);
				encontradaCoincidencia = true;
			}
		}

		if (!encontradaCoincidencia) {
			vidas--;
		}
	}

	private void comprobarResultado() {
		if (letrasAdivinadas.contains('-') && vidas == 0) {
			partidaFinalizada = true;
			System.out.println("Lo siento, has perdido la partida");
		} else if (!letrasAdivinadas.contains('-')) {
			System.out.println("¡¡Lo has hecho de lujo, has adivinado la palabra!!");
			partidaFinalizada = true;
		}
	}

	private void reset() {
		this.vidas = 5;
		this.partidaFinalizada = false;
		this.letrasAdivinadas.clear();
		this.intentos = 0;
	}
}
