public class Peliculas {
    private String titulo;
    private Categorias categoria;

    // El constructor inicializa el objeto en el momento de crearlo
    public Peliculas(String titulo, Categorias categoria) {
        this.titulo = titulo;
        this.categoria = categoria;
    }

    public String getTitulo() {
        return titulo;
    }

    public Categorias getCategoria() {
        return categoria;
    }

    // toString() define cómo se imprime el objeto
    @Override
    public String toString() {
        return titulo + " (" + categoria + ")";
    }
}