package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import modelo.*;

class SerieDeTVTest {
    private SerieDeTV serie;

    @BeforeEach
    void setUp() {
        serie = new SerieDeTV("Breaking Bad", 47, "Drama", 5);
    }

    @Test
    void testCreacion() {
        assertEquals("Breaking Bad", serie.getTitulo());
        assertEquals(5, serie.getNumTemporadas());
    }

    @Test
    void testAgregarTemporada() {
        serie.agregarTemporada(new Temporada(1, 7, "Pilot"));
        assertEquals(1, serie.getTemporadas().size());
    }
}