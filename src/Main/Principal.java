package Main;

import Implementacion.LogicaMetodos;
import Modelo.Alumnos;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Declarar un arreglo
		int nombreArreglo[] = new int[5];
		int nombreArr[] = { 250, 100, 23, 145, 122, 432, 107, 109, 265, 194, 1 };

		for (int i = 0; i <= nombreArr.length; i++) {

		}
		
		System.out.println("Hola mundo");
		
		System.out.println("Ten un excelente incio de semana");

		// Coleccion de objetos
		Alumnos alumno = new Alumnos(3252354, "Eduardo Trujillo", 24, 'M');
		Alumnos alumno2 = new Alumnos(44656, "Jose Martinez", 25, 'M');
		Alumnos alumno3 = new Alumnos(8798797, "Mara Nose", 22, 'F');

		// Realizar la instacia de clase LogicaMetodos
		LogicaMetodos imp = new LogicaMetodos();

		// Utilizar los metodos que pusimos

		// Guardar
		imp.guardar(alumno);
		imp.guardar(alumno2);
		imp.guardar(alumno3);

		// Mostrar
		System.out.println(imp.mostrar());

		// Objeto con reseva de espacio en memoria
		Alumnos alumnoEnco = null;

		// Buscar
		alumnoEnco = imp.buscar(1);
		System.out.println("Se encontro el registro");
		System.out.println(alumnoEnco);

		// Editar
		alumnoEnco.setNombre("Luis Tecua");
		alumnoEnco.setEdad(27);

		// Mostrar
		System.out.println("Datos actualizados");
		System.out.println(imp.mostrar());

		// Eliminar
		imp.eliminar(0);

		// Mostrar
		System.out.println("Datos despues de la eliminacion");
		System.out.println(imp.mostrar());

	}

}
