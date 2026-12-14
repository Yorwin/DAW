package Empleados;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class MainConMap {
	public static void main(String[] args) {

		// Lista original de empleados. El orden en el que se escriben aquí
		// es el orden que se respetará dentro de cada departamento.
		List<Empleado> empleados = List.of(new Empleado("Ana", "Desarrollo", 30000.0),
				new Empleado("Luis", "Ventas", 25000.0), new Empleado("María", "Desarrollo", 35000.0),
				new Empleado("Carlos", "Ventas", 27000.0), new Empleado("Elena", "Diseño", 28000.0));

		// Agrupamos los empleados por departamento.
		// El resultado es un Map donde:
		// - la clave es el nombre del departamento (String)
		// - el valor es la lista de empleados de ese departamento
		Map<String, List<Empleado>> porDepartamento = empleados.stream()
				.collect(Collectors.groupingBy(Empleado::getDepartamento, // criterio de agrupación: el departamento
						TreeMap::new, // TreeMap ordena las claves alfabéticamente
										// (sin esto, HashMap no garantiza ningún orden)
						Collectors.toList())); // los empleados de cada grupo se guardan en una lista
												// y mantienen su orden original

		// Recorremos el mapa: en cada vuelta tenemos un departamento y su lista de
		// empleados.
		// Como es un TreeMap, los departamentos salen ordenados: Desarrollo, Diseño,
		// Ventas.
		porDepartamento.forEach((departamento, lista) -> {

			// Imprimimos el nombre del departamento como cabecera
			System.out.println(departamento + ":");

			// Imprimimos cada empleado del departamento, en el orden original de la lista
			lista.forEach(e -> System.out.println("- " + e.getNombre() + ": " + e.getSalario() + "€"));

			// Calculamos el salario medio del departamento:
			// mapToDouble -> convierte cada Empleado en su salario (double)
			// average() -> calcula la media (devuelve un OptionalDouble)
			// orElse(0.0) -> valor por defecto si la lista estuviera vacía
			double media = lista.stream().mapToDouble(Empleado::getSalario).average().orElse(0.0);

			// Imprimimos la media. El "\n" final deja una línea en blanco
			// para separar un departamento del siguiente.
			System.out.println("Salario medio: " + media + "€\n");
		});
	}
}