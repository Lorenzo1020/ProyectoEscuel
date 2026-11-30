package Interface;

import java.util.List;

import Modelo.Alumnos;

//interface es una plantilla para declarar metodos vacios(abstractos)
public interface MetodosAlumnos {

	// Metodos:
	// Procedimientos--- no tiene valor de retorno
	// Sintaxis: modificadorAcceso void(vacio) nombreMetodo(parametros o argumentos
	// / valores de entrada);

	// Funciones---siempre tienen valor de retorno
	// Sintaxis: modificadorAcceso tipoRetorno(o valor de salida)
	// nombreMetodo(parametros o argumentos / valores de entrada)

	// Metodos del crud basico

	public void guardar(Alumnos alumno);

	public List<Alumnos> mostrar();

	public Alumnos buscar(int indice);

	public void eliminar(int indice);

}