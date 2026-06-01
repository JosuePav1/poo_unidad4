package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import modelo.*;

class PeliculaTest {
    private Pelicula pelicula;
    private Actor actor;

    @BeforeEach
    void setUp() {
        pelicula = new Pelicula("Avatar", 125, "Accion", "20th Century");
        actor = new Actor("Sam", "Worthington", "Australia");
    }

    @Test
    void testCreacion() {
        assertEquals("Avatar", pelicula.getTitulo());
        assertEquals(125, pelicula.getDuracionEnMinutos());
    }

    @Test
    void testAgregarActor() {
        pelicula.agregarActor(actor);
        assertEquals(1, pelicula.getActores().size());
    }

    @Test
    void testMostrarDetalles() {
        pelicula.agregarActor(actor);
        assertTrue(pelicula.mostrarDetalles().contains("Avatar"));
    }

    @Test
    void testToCSV() {
        pelicula.agregarActor(actor);
        assertTrue(pelicula.toCSV().startsWith("PELICULA"));
    }
}