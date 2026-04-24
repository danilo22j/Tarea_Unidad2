/**
 * Class SerieDeTV
 */
package Unidad2;

// Subclase SerieDeTV que extiende de ContenidoAudiovisual
public class SerieDeTV extends ContenidoAudiovisual {
    private int temporadas;
    private Temporada tempordaAgregada;

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int temporadas) {
        super(titulo, duracionEnMinutos, genero);
        this.temporadas = temporadas;
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }
    
    //Metodo para la Composicion la informacion de la temporada
    public void agregarTemporada(int numero, int episodios) {
    	this.tempordaAgregada = new Temporada(numero, episodios);
	}
    
    @Override
    public void mostrarDetalles() {
    	if (tempordaAgregada != null) {
    		System.out.println("Detalles de la Serie:");
            System.out.println("ID: " + getId());
            System.out.println("Título: " + getTitulo());
            System.out.println("Duración en minutos: " + getDuracionEnMinutos());
            System.out.println("Género: " + getGenero());
            System.out.println("Temporadas: " + this.temporadas);
            System.out.println("Nueva Temporada: "+ tempordaAgregada.getInfo());
            System.out.println();
		}else {
			System.out.println("Detalles de la Serie:");
            System.out.println("ID: " + getId());
            System.out.println("Título: " + getTitulo());
            System.out.println("Duración en minutos: " + getDuracionEnMinutos());
            System.out.println("Género: " + getGenero());
            System.out.println("Temporadas: " + this.temporadas);
            System.out.println("No hay nuevas temporadas ");
            System.out.println();
		}
        
    }
}