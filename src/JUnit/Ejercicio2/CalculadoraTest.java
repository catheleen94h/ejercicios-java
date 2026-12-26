package JUnit.Ejercicio2;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    @Test
    void pruebaMetodoRestar(){

        assertEquals(10, Calculadora.restar(15,5));

        assertEquals(-4, Calculadora.restar(8,12));

    }

    @Test
    void pruebaNumeroPositivo(){

        assertTrue(Calculadora.esPositivo(7));

        assertFalse(Calculadora.esPositivo(-3));

    }

}
