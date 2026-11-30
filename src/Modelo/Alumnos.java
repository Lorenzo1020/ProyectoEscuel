package Modelo;

public class Alumnos {

	private long matricula;
	private String nombre;
	private int edad;
	private char sexo;
	

	public Alumnos(long matricula, String nombre, int edad, char sexo) {
		this.matricula = matricula;
		this.nombre = nombre;
		this.edad = edad;
		this.sexo = sexo;
	}

	// Polimorfismo de sobreescritura
	@Override
	public String toString() {
		return "Alumnos [matricula=" + matricula + ", nombre=" + nombre + ", edad=" + edad + ", sexo=" + sexo + "]\n";
	}

	public long getMatricula() {
		return matricula;
	}

	public void setMatricula(long matricula) {
		this.matricula = matricula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public char getSexo() {
		return sexo;
	}

	public void setSexo(char sexo) {
		this.sexo = sexo;
	}

}