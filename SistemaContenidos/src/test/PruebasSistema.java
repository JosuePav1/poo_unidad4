package test;

import modelo.*;
import servicio.ArchivoService;
import java.util.*;

public class PruebasSistema {
    
    private static int pruebasPasadas = 0;
    private static int pruebasFallidas = 0;

    public static void main(String[] args) {
        System.out.println("========== PRUEBAS UNITARIAS ==========\n");
        
        probarCreacionPelicula();
        probarAgregarActor();
        probarMostrarDetallesPelicula();
        probarCSVPelicula();
        
        probarCreacionSerie();
        probarAgregarTemporada();
        probarMostrarDetallesSerie();
        
        probarCreacionDocumental();
        probarAgregarInvestigador();
        probarMostrarDetallesDocumental();
        
        probarArchivoService();
        
        System.out.println("\n========== RESULTADOS ==========");
        System.out.println("Pruebas pasadas: " + pruebasPasadas);
        System.out.println("Pruebas fallidas: " + pruebasFallidas);
        
        if (pruebasFallidas == 0) {
            System.out.println("✅ TODAS LAS PRUEBAS PASARON");
        } else {
            System.out.println("❌ HAY PRUEBAS FALLIDAS");
        }
    }

    // Método para verificar
    private static void verificar(String prueba, boolean condicion) {
        if (condicion) {
            System.out.println("✅ " + prueba + " - PASO");
            pruebasPasadas++;
        } else {
            System.out.println("❌ " + prueba + " - FALLO");
            pruebasFallidas++;
        }
    }

    // Pruebas de Pelicula
    private static void probarCreacionPelicula() {
        System.out.println("--- Pruebas de Pelicula ---");
        Pelicula p = new Pelicula("Avatar", 125, "Accion", "20th Century");
        verificar("Titulo correcto", p.getTitulo().equals("Avatar"));
        verificar("Duracion correcta", p.getDuracionEnMinutos() == 125);
        verificar("Genero correcto", p.getGenero().equals("Accion"));
    }

    private static void probarAgregarActor() {
        Pelicula p = new Pelicula("Avatar", 125, "Accion", "20th Century");
        Actor a = new Actor("Sam", "Worthington", "Australia");
        p.agregarActor(a);
        verificar("Agregar actor", p.getActores().size() == 1);
    }

    private static void probarMostrarDetallesPelicula() {
        Pelicula p = new Pelicula("Avatar", 125, "Accion", "20th Century");
        Actor a = new Actor("Sam", "Worthington", "Australia");
        p.agregarActor(a);
        String detalles = p.mostrarDetalles();
        verificar("Detalles contiene titulo", detalles.contains("Avatar"));
        verificar("Detalles contiene actor", detalles.contains("Sam"));
    }

    private static void probarCSVPelicula() {
        Pelicula p = new Pelicula("Avatar", 125, "Accion", "20th Century");
        Actor a = new Actor("Sam", "Worthington", "Australia");
        p.agregarActor(a);
        String csv = p.toCSV();
        verificar("CSV empieza con PELICULA", csv.startsWith("PELICULA"));
        verificar("CSV contiene titulo", csv.contains("Avatar"));
    }

    // Pruebas de SerieDeTV
    private static void probarCreacionSerie() {
        System.out.println("\n--- Pruebas de SerieDeTV ---");
        SerieDeTV s = new SerieDeTV("Breaking Bad", 47, "Drama", 5);
        verificar("Titulo correcto", s.getTitulo().equals("Breaking Bad"));
        verificar("Genero correcto", s.getGenero().equals("Drama"));
    }

    private static void probarAgregarTemporada() {
        SerieDeTV s = new SerieDeTV("Breaking Bad", 47, "Drama", 5);
        Temporada t = new Temporada(1, 7, "Pilot");
        s.agregarTemporada(t);
        verificar("Agregar temporada", s.getTemporadas().size() == 1);
    }

    private static void probarMostrarDetallesSerie() {
        SerieDeTV s = new SerieDeTV("Breaking Bad", 47, "Drama", 5);
        s.agregarTemporada(new Temporada(1, 7, "Pilot"));
        String detalles = s.mostrarDetalles();
        verificar("Detalles contiene titulo", detalles.contains("Breaking Bad"));
        verificar("Detalles contiene temporada", detalles.contains("Pilot"));
    }

    // Pruebas de Documental
    private static void probarCreacionDocumental() {
        System.out.println("\n--- Pruebas de Documental ---");
        Documental d = new Documental("Cosmos", 45, "Science", "Astronomy");
        verificar("Titulo correcto", d.getTitulo().equals("Cosmos"));
        verificar("Tema correcto", d.getTema().equals("Astronomy"));
    }

    private static void probarAgregarInvestigador() {
        Documental d = new Documental("Cosmos", 45, "Science", "Astronomy");
        Investigador inv = new Investigador("Carl", "Sagan", "Astrofisica");
        d.agregarInvestigador(inv);
        verificar("Agregar investigador", d.getInvestigadores().size() == 1);
    }

    private static void probarMostrarDetallesDocumental() {
        Documental d = new Documental("Cosmos", 45, "Science", "Astronomy");
        Investigador inv = new Investigador("Carl", "Sagan", "Astrofisica");
        d.agregarInvestigador(inv);
        String detalles = d.mostrarDetalles();
        verificar("Detalles contiene titulo", detalles.contains("Cosmos"));
        verificar("Detalles contiene investigador", detalles.contains("Sagan"));
    }

    // Prueba de ArchivoService
    private static void probarArchivoService() {
        System.out.println("\n--- Pruebas de ArchivoService ---");
        ArchivoService servicio = new ArchivoService();
        try {
            String ruta = "datos/test_prueba.csv";
            List<String> datos = Arrays.asList("linea1", "linea2");
            servicio.escribir(ruta, datos);
            List<String> leidos = servicio.leer(ruta);
            verificar("Escribir y leer archivo", leidos.size() == 2);
            verificar("Primera linea correcta", leidos.get(0).equals("linea1"));
        } catch (Exception e) {
            System.out.println("❌ Error en prueba de archivo: " + e.getMessage());
            pruebasFallidas++;
        }
    }
}