package Implementacion;

import java.util.ArrayList;
import java.util.List;

import Interface.MetodosAlumnos;
import Modelo.Alumnos;

public class LogicaMetodos implements MetodosAlumnos{
	
	private List<Alumnos> lista = new ArrayList<Alumnos>();

	//Polimorfismo de Sobreescritura
	@Override
	public void guardar(Alumnos alumno) {
		// TODO Auto-generated method stub
		lista.add(alumno);
	}

	@Override
	public List<Alumnos> mostrar() {
		// TODO Auto-generated method stub
		return lista;
	}

	@Override
	public Alumnos buscar(int indice) {
		// TODO Auto-generated method stub
		return lista.get(indice);
	}

	@Override
	public void eliminar(int indice) {
		// TODO Auto-generated method stub
		lista.remove(indice);
	}

}
