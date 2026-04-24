package Unidad2;

public class Stream extends ContenidoAudiovisual {

	private String redSocial;
	private Productor productor;
	
	
	
	public Stream(String titulo, int duracionEnMinutos, String genero, String redSocial) {
		super(titulo, duracionEnMinutos, genero);
		this.redSocial = redSocial;
	}

	public void setProductor(Productor productor) {
		this.productor = productor;
	}

	@Override
	public void mostrarDetalles() {
		System.out.println("Detalles del Stream: ");
		System.out.println("ID: " + getId());
		System.out.println("El Stream esta en la Red Social de: " + redSocial);
		System.out.println("El usuario es: "+ productor.getNombre());
		System.out.println("El juego es : " + getTitulo());
		System.out.println("Tiempo aproximado del Stream: "+getDuracionEnMinutos());
		System.out.println("Gracias por ingresar al Stream");
		System.out.println();
	}

}
