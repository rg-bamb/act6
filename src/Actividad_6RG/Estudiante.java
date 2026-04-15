package Actividad_6RG;

public class Estudiante extends Persona {
	private int legajo;
	private int aingreso;
	private String carrera;
	private int materiaAprob;
	
	public Estudiante(String nombre, String email, int telefono, String direccion, int legajo, int aingreso, String carrera, int materiaAprob) {
		super(nombre, email, telefono, direccion);
		this.legajo = legajo;
		this.aingreso = aingreso;
		this.carrera = carrera;
		this.materiaAprob = materiaAprob;
	}

	public int getLegajo() {
		return legajo;
	}

	public int getAingreso() {
		return aingreso;
	}

	public String getCarrera() {
		return carrera;
	}

	public int getMateriaAprob() {
		return materiaAprob;
	}
	
	public void mostrarDatos () {
		System.out.println("nombre: " + getNombre());
		System.out.println("email: " + getEmail());
		System.out.println("telefono: " + getTelefono());
		System.out.println("direccion: " + getDireccion());
		System.out.println("legajo: " + getLegajo());
		System.out.println("fecha de ingreso: " + getAingreso());
		System.out.println("carrera: " + getCarrera());
		System.out.println("materias aprobadas: " + getMateriaAprob());
	}
}