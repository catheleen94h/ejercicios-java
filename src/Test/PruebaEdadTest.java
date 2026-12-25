package Test;

import JUnit.PruebaEdad;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PruebaEdadTest {

    @Test
    void probarMayorDeEdad() {

        assertTrue(PruebaEdad.esMayorDeEdad(20));

        assertFalse(PruebaEdad.esMayorDeEdad(15));

    }

}