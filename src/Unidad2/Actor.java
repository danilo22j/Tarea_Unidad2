package Unidad2;

public class Actor {
	private String nombre;
	
	
	public Actor(String nombre) {
		this.nombre = nombre;
	}
	
	//Getter y Setter 
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
		
	}

}
