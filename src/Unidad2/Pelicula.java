/**
 * Class Pelicula
 */
package Unidad2;

// Subclase Pelicula que extiende de ContenidoAudiovisual
public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private Actor actorPrincipal;

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }
    
    //Aqui agregamos al actor
    public void setActorPrincipal(Actor actor) {
    	this.actorPrincipal = actor;
    }
    
    @Override
    public void mostrarDetalles() {        
        if(actorPrincipal !=null) {
        	System.out.println("Detalles de la película:");
            System.out.println("ID: " + getId());
            System.out.println("Título: " + getTitulo());
            System.out.println("Actor Principal: "+ actorPrincipal.getNombre());
            System.out.println("Duración en minutos: " + getDuracionEnMinutos());
            System.out.println("Género: " + getGenero());
            System.out.println("Estudio: " + estudio);
            System.out.println();
        }else {
        	System.out.println("Detalles de la película:");
            System.out.println("ID: " + getId());
            System.out.println("Título: " + getTitulo());
            System.out.println("Actor Principal: Varios");
            System.out.println("Duración en minutos: " + getDuracionEnMinutos());
            System.out.println("Género: " + getGenero());
            System.out.println("Estudio: " + estudio);
            System.out.println();
		}
    }
}