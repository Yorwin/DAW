package Empleados;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {

		ArrayList<Empleado> listaEmpleados = new ArrayList<Empleado>();

		Empleado ana = new Empleado("Ana", "Desarrollo", 30000);
		Empleado luis = new Empleado("Luis", "Ventas", 25000);
		Empleado maria = new Empleado("Maria", "Desarrollo", 35000);
		Empleado carlos = new Empleado("Carlos", "Ventas", 27000);
		Empleado elena = new Empleado("Elena", "Diseño", 28000);

		listaEmpleados.add(ana);
		listaEmpleados.add(luis);
		listaEmpleados.add(maria);
		listaEmpleados.add(carlos);
		listaEmpleados.add(elena);

		System.out.println("Desarrollo: ");

		listaEmpleados.stream().filter(e -> e.getDepartamento().equals("Desarrollo"))
				.forEach(e -> System.out.println("- " + e.getNombre() + ":" + e.getSalario()));
		System.out.println(
				"Salario medio: " + listaEmpleados.stream().filter(e -> e.getDepartamento().equals("Desarrollo"))
						.mapToDouble(e -> e.getSalario()).average().getAsDouble() + "\n");

		System.out.println("Diseño: ");
		listaEmpleados.stream().filter(e -> e.getDepartamento().equals("Diseño"))
				.forEach(e -> System.out.println("- " + e.getNombre() + ": " + e.getSalario()));
		System.out.println("Salario medio: " + listaEmpleados.stream().filter(e -> e.getDepartamento().equals("Diseño"))
				.mapToDouble(e -> e.getSalario()).average().getAsDouble() + "\n");

		System.out.println("Ventas: ");
		listaEmpleados.stream().filter(e -> e.getDepartamento().equals("Ventas"))
				.forEach(e -> System.out.println("- " + e.getNombre() + ": " + e.getSalario()));
		System.out.println("Salario medio: " + listaEmpleados.stream().filter(e -> e.getDepartamento().equals("Ventas"))
				.mapToDouble(e -> e.getSalario()).average().getAsDouble() + "\n");
	}

}
