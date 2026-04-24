package poo;
import Unidad2.*;

public class PruebaAudioVisual {
	public static void main(String[] args) {


        // Crear instancias de las subclases
        ContenidoAudiovisual[] contenidos = new ContenidoAudiovisual[5];
        
        Pelicula peli = new Pelicula ("Mision Imposible", 125, "Accion", "Paramount Picture");
        //Agregamos el actor a la pelicula
        Actor protragonista = new Actor("Tom Cruz");
        peli.setActorPrincipal(protragonista);
        contenidos[0] = peli;

        
        SerieDeTV serie = new SerieDeTV("Game of Thrones", 60, "Fantasy", 8);
        //Agregamos la Nueva Temporada 
        serie.agregarTemporada(9, 10);
        contenidos[1] = serie;
        

        Documental documental= new Documental("La lista de Schindler", 195, "Segunda Guerra Mundial", "Historia");
        //Agregamos al Invetigador al Documental
        Investigador detective = new Investigador("Fernando S. Carrascosa");        		
        documental.setDetective(detective);
        contenidos[2] = documental;
        
        Stream strea = new Stream("Resident evel 4", 120, "Accion", "twitch");
        Productor productor = new Productor("Javier D.");
        strea.setProductor(productor);
        contenidos[3] = strea;
        
        Tiktok tikt = new Tiktok("Juego de cartas UNO", 120, "Comedia", "Don't stad the party");
        tikt.setProductor(productor);
        contenidos[4] = tikt;
        
        // Mostrar los detalles de cada contenido audiovisual
        for (ContenidoAudiovisual contenido : contenidos) {
            contenido.mostrarDetalles();
        }
    }
}