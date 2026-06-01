package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import servicio.ArchivoService;
import java.util.*;

class ArchivoServiceTest {
    private ArchivoService servicio = new ArchivoService();

    @Test
    void testEscribirYLeer() throws Exception {
        String ruta = "datos/test.csv";
        List<String> datos = Arrays.asList("hola", "mundo");
        servicio.escribir(ruta, datos);
        List<String> leidos = servicio.leer(ruta);
        assertEquals(2, leidos.size());
        assertEquals("hola", leidos.get(0));
    }
}