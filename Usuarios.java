public class Usuarios {
    private String nombre;
    private ListaDeReproduccion miLista; // Composición: un usuario tiene una lista

    public Usuarios(String nombre) {
        this.nombre = nombre;
        this.miLista = new ListaDeReproduccion("Favoritas de " + nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void seleccionarPelicula(Peliculas pelicula) {
        miLista.agregarPelicula(pelicula);
    }

    public void verMiLista() {
        miLista.mostrarLista();
    }
}