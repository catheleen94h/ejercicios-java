package JUnit.Ejercicio4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ValidadEdadTest {

    @Test
    void edadPositivaNoLanzaExcepcion(){
        assertTrue(ValidarEdad.esPositivo(0));
        assertTrue(ValidarEdad.esPositivo(20));
        assertTrue(ValidarEdad.esPositivo(15));
    }
    @Test
    void edadNegativaLanzaExcepcion(){
        assertThrows(IllegalArgumentException.class, () -> {
            ValidarEdad.esPositivo(-5);
        });
    }
}
