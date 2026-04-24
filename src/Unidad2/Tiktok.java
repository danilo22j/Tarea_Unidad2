package Unidad2;

public class Tiktok extends ContenidoAudiovisual {
	
	private String musica;
	private Productor productor;
	
	
	public Tiktok(String titulo, int duracionEnMinutos, String genero, String musica) {
		super(titulo, duracionEnMinutos, genero);
		this.musica = musica;
	}
	
	public void setProductor(Productor productor) {
		this.productor = productor;
	}

	@Override
	public void mostrarDetalles() {
		System.out.println("Detalles del TikTok: ");
        System.out.println("ID: " + getId());
        System.out.println("El usuario es: "+ productor.getNombre());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " seg");
        System.out.println("Música: " + musica);	
        System.out.println();
	}

}
