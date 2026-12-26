package JUnit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PruebaEdadTest {

    @Test
    void probarMayorDeEdad() {

        assertTrue(PruebaEdad.esMayorDeEdad(25));

        assertFalse(PruebaEdad.esMayorDeEdad(16));


        assertEquals(25, PruebaEdad.sumar(10, 15));

    }

}