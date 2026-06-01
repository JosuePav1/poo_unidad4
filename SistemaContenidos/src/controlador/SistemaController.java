package controlador;

import modelo.*;
import servicio.ArchivoService;
import vista.ConsolaVista;
import java.util.*;

public class SistemaController {
    private List<Pelicula> peliculas = new ArrayList<>();
    private List<SerieDeTV> series = new ArrayList<>();
    private List<Documental> documentales = new ArrayList<>();
    private List<Actor> actores = new ArrayList<>();
    private List<Investigador> investigadores = new ArrayList<>();
    private ConsolaVista vista = new ConsolaVista();
    private ArchivoService archivo = new ArchivoService();

    public void iniciar() {
        vista.mensaje("Sistema iniciado");
        if (!cargarDesdeCSV()) {
            cargarDatosPorDefecto();
        }
        mostrarMenu();
    }

    private boolean cargarDesdeCSV() {
        try {
            List<String> lineasActores = archivo.leer("datos/actores.csv");
            for (String linea : lineasActores) {
                actores.add(Actor.fromCSV(linea));
            }
            vista.mensaje("Actores cargados: " + actores.size());

            List<String> lineasInv = archivo.leer("datos/investigadores.csv");
            for (String linea : lineasInv) {
                investigadores.add(Investigador.fromCSV(linea));
            }
            vista.mensaje("Investigadores cargados: " + investigadores.size());

            List<String> lineasPeliculas = archivo.leer("datos/peliculas.csv");
            for (String linea : lineasPeliculas) {
                String[] partes = linea.split(",");
                Pelicula p = new Pelicula(partes[1], Integer.parseInt(partes[2]), partes[3], partes[4]);
                for (int i = 5; i < partes.length; i++) {
                    int idActor = Integer.parseInt(partes[i]);
                    for (Actor a : actores) {
                        if (a.getId() == idActor) {
                            p.agregarActor(a);
                        }
                    }
                }
                peliculas.add(p);
            }
            vista.mensaje("Peliculas cargadas: " + peliculas.size());

            List<String> lineasSeries = archivo.leer("datos/series.csv");
            for (String linea : lineasSeries) {
                String[] partes = linea.split(",");
                SerieDeTV s = new SerieDeTV(partes[1], Integer.parseInt(partes[2]), partes[3], Integer.parseInt(partes[4]));
                for (int i = 5; i < partes.length; i += 3) {
                    if (i + 2 < partes.length) {
                        Temporada t = new Temporada(
                            Integer.parseInt(partes[i]),
                            Integer.parseInt(partes[i+1]),
                            partes[i+2]
                        );
                        s.agregarTemporada(t);
                    }
                }
                series.add(s);
            }
            vista.mensaje("Series cargadas: " + series.size());

            List<String> lineasDoc = archivo.leer("datos/documentales.csv");
            for (String linea : lineasDoc) {
                String[] partes = linea.split(",");
                Documental d = new Documental(partes[1], Integer.parseInt(partes[2]), partes[3], partes[4]);
                for (int i = 5; i < partes.length; i++) {
                    int idInv = Integer.parseInt(partes[i]);
                    for (Investigador inv : investigadores) {
                        if (inv.getId() == idInv) {
                            d.agregarInvestigador(inv);
                        }
                    }
                }
                documentales.add(d);
            }
            vista.mensaje("Documentales cargados: " + documentales.size());

            return true;
        } catch (Exception e) {
            vista.error("No se pudieron cargar CSV: " + e.getMessage());
            return false;
        }
    }

    private void cargarDatosPorDefecto() {
        vista.mensaje("Cargando datos por defecto...");
        Actor a1 = new Actor("Sam", "Worthington", "Australia");
        Actor a2 = new Actor("Zoe", "Saldana", "Estados Unidos");
        actores.add(a1);
        actores.add(a2);

        Pelicula p1 = new Pelicula("Avatar", 125, "Accion", "20th Century");
        p1.agregarActor(a1);
        p1.agregarActor(a2);
        peliculas.add(p1);

        SerieDeTV s1 = new SerieDeTV("Game of Thrones", 60, "Fantasy", 8);
        s1.agregarTemporada(new Temporada(1, 10, "Winter is Coming"));
        series.add(s1);

        Investigador inv1 = new Investigador("Carl", "Sagan", "Astrofisica");
        investigadores.add(inv1);

        Documental d1 = new Documental("Cosmos", 45, "Science", "Astronomy");
        d1.agregarInvestigador(inv1);
        documentales.add(d1);
    }

    public void guardarDatos() {
        try {
            List<String> lineasP = new ArrayList<>();
            for (Pelicula p : peliculas) lineasP.add(p.toCSV());
            archivo.escribir("datos/peliculas.csv", lineasP);

            List<String> lineasA = new ArrayList<>();
            for (Actor a : actores) lineasA.add(a.toCSV());
            archivo.escribir("datos/actores.csv", lineasA);

            List<String> lineasI = new ArrayList<>();
            for (Investigador inv : investigadores) lineasI.add(inv.toCSV());
            archivo.escribir("datos/investigadores.csv", lineasI);

            vista.mensaje("Datos guardados correctamente");
        } catch (Exception e) {
            vista.error("Error al guardar: " + e.getMessage());
        }
    }

    private void mostrarMenu() {
        int op;
        do {
            op = vista.mostrarMenu();
            switch (op) {
                case 1: vista.mostrarPeliculas(peliculas); break;
                case 2: vista.mostrarSeries(series); break;
                case 3: vista.mostrarDocumentales(documentales); break;
                case 4:
                    vista.mostrarPeliculas(peliculas);
                    vista.mostrarSeries(series);
                    vista.mostrarDocumentales(documentales);
                    break;
                case 5: guardarDatos(); break;
                case 6: vista.mensaje("Hasta luego!"); break;
                default: vista.error("Opcion no valida");
            }
        } while (op != 6);
    }

    public List<Pelicula> getPeliculas() { return peliculas; }
    public List<SerieDeTV> getSeries() { return series; }
    public List<Documental> getDocumentales() { return documentales; }
    public List<Actor> getActores() { return actores; }
    public List<Investigador> getInvestigadores() { return investigadores; }
}