package vista;

import java.util.List;
import java.util.Scanner;
import modelo.*;

public class ConsolaVista {
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n========== MENU ==========");
        System.out.println("1. Ver Peliculas");
        System.out.println("2. Ver Series");
        System.out.println("3. Ver Documentales");
        System.out.println("4. Ver Todo");
        System.out.println("5. Guardar Datos");
        System.out.println("6. Salir");
        System.out.print("Opcion: ");
        int op = scanner.nextInt();
        scanner.nextLine();
        return op;
    }

    public void mostrarPeliculas(List<Pelicula> lista) {
        for (Pelicula p : lista) {
            System.out.println(p.mostrarDetalles());
        }
    }

    public void mostrarSeries(List<SerieDeTV> lista) {
        for (SerieDeTV s : lista) {
            System.out.println(s.mostrarDetalles());
        }
    }

    public void mostrarDocumentales(List<Documental> lista) {
        for (Documental d : lista) {
            System.out.println(d.mostrarDetalles());
        }
    }

    public void mensaje(String msg) {
        System.out.println("[INFO] " + msg);
    }

    public void error(String msg) {
        System.out.println("[ERROR] " + msg);
    }
}