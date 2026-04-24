/**
 * Class Documental
 */
package Unidad2;

// Subclase Documental que extiende de ContenidoAudiovisual
public class Documental extends ContenidoAudiovisual {
    private String tema;
    private Investigador detective;

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }
    
    public void setDetective(Investigador investigador) {
		this.detective = investigador;
	}
    
    @Override
    public void mostrarDetalles() {
        if (detective != null) {
        	System.out.println("Detalles del Documental:");
            System.out.println("ID: " + getId());
            System.out.println("Título: " + getTitulo());
            System.out.println("Duración en minutos: " + getDuracionEnMinutos());
            System.out.println("Género: " + getGenero());
            System.out.println("Tema: " + this.tema);
            System.out.println("Investigador: " + detective.getNombre());
            System.out.println();
		}else {
			System.out.println("Detalles del Documental:");
	        System.out.println("ID: " + getId());
	        System.out.println("Título: " + getTitulo());
	        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
	        System.out.println("Género: " + getGenero());
	        System.out.println("Tema: " + this.tema);
	        System.out.println("Investigador: Anonimo");
	        System.out.println();
		}
    	
    }
}