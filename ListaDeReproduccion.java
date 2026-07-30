import java.util.ArrayList;
import java.util.List;

public class ListaDeReproduccion {
    private String nombreLista;
    private List<Peliculas> peliculas;

    public ListaDeReproduccion(String nombreLista) {
        this.nombreLista = nombreLista;
        this.peliculas = new ArrayList<>(); // Estructura dinámica
    }

    public void agregarPelicula(Peliculas pelicula) {
        peliculas.add(pelicula);
        System.out.println("Película '" + pelicula.getTitulo() + "' agregada a " + nombreLista);
    }

    public void mostrarLista() {
        System.out.println("--- Lista: " + nombreLista + " ---");
        for (Peliculas p : peliculas) {
            System.out.println("- " + p.toString());
        }
    }
}