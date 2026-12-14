import java.util.ArrayList;

public class ListaDeTareas {

	public static void main(String[] args) {
		/*
		 * Crea un programa que almacene tareas en un ArrayList de String. Añade al
		 * menos cuatro tareas, muestra la lista numerada y elimina una tarea por su
		 * nombre. Después, muestra la lista actualizada y el número de tareas
		 * restantes.
		 */
		
		ArrayList<String> listaDeTareas = new ArrayList<String>();
		
		listaDeTareas.add("Estudiar Java");
		listaDeTareas.add("Hacer la compra");
		listaDeTareas.add("Practica ejercicios");
		listaDeTareas.add("Leer");
		
		System.out.println("Lista de Tareas");
		for(int i = 0; i < listaDeTareas.size(); i++) {
			System.out.printf("%d. %s \n", i + 1, listaDeTareas.get(i));
		}
		
		System.out.println("\nEliminando: " + listaDeTareas.get(3));
		listaDeTareas.remove("Leer");	
		System.out.println("Tareas restantes: " + listaDeTareas.size());
		for(int i = 0; i < listaDeTareas.size(); i++) {
			System.out.printf("%d. %s \n", i + 1, listaDeTareas.get(i));
		}
	}

}
