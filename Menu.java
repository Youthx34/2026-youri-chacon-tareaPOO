import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Menu {
    private List<Peliculas> catalogo;
    private Usuarios usuarioActual;

    public Menu() {
        catalogo = new ArrayList<>();
        // Precargar películas
        catalogo.add(new Peliculas("Inception", Categorias.CIENCIA_FICCION));
        catalogo.add(new Peliculas("Superbad", Categorias.COMEDIA));
        catalogo.add(new Peliculas("Gladiador", Categorias.ACCION));
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Bienvenido a JavaFlix. Ingresa tu nombre: ");
        String nombre = scanner.nextLine();
        usuarioActual = new Usuarios(nombre);

        int opcion = 0;
        // Bucle do-while para el menú[cite: 1]
        do {
            System.out.println("\n1. Ver Catálogo y Seleccionar Película");
            System.out.println("2. Ver Mi Lista de Reproducción");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();

            if (opcion == 1) {
                System.out.println("\nCatálogo:");
                for (int i = 0; i < catalogo.size(); i++) {
                    System.out.println((i + 1) + ". " + catalogo.get(i).toString());
                }
                System.out.print("Selecciona el número de película para agregar a tu lista: ");
                int seleccion = scanner.nextInt();
                if (seleccion > 0 && seleccion <= catalogo.size()) {
                    usuarioActual.seleccionarPelicula(catalogo.get(seleccion - 1));
                }
            } else if (opcion == 2) {
                usuarioActual.verMiLista();
            }
        } while (opcion != 3);
        
        System.out.println("¡Gracias por usar JavaFlix!");
        scanner.close();
    }
}