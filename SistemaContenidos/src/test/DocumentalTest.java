package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import modelo.*;

class DocumentalTest {
    private Documental documental;

    @BeforeEach
    void setUp() {
        documental = new Documental("Cosmos", 45, "Science", "Astronomy");
    }

    @Test
    void testCreacion() {
        assertEquals("Cosmos", documental.getTitulo());
        assertEquals("Astronomy", documental.getTema());
    }

    @Test
    void testAgregarInvestigador() {
        Investigador inv = new Investigador("Carl", "Sagan", "Astrofisica");
        documental.agregarInvestigador(inv);
        assertEquals(1, documental.getInvestigadores().size());
    }
}