package Actividad_6RG;

public class Persona {
	private String nombre;
	private String email;
	private int telefono;
	private String direccion;

	public Persona(String nombre, String email, int telefono, String direccion) {
		this.nombre = nombre;
		this.email = email;
		this.telefono = telefono;
		this.direccion = direccion;
	}

	public String getNombre() {
		return nombre;
	}

	public String getEmail() {
		return email;
	}

	public int getTelefono() {
		return telefono;
	}

	public String getDireccion() {
		return direccion;
	}

}