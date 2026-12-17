package gestionAlumnosPorMatricula;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Alumno {
	private String matricula;
	private String nombre;
	private double nota;

	public void mostrarAlumno() {
		System.out.printf("%s - %s - Nota: %.2f \n", matricula, nombre, nota);
	}
}
