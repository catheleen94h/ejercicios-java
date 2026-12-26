package JUnit.Ejercicio5;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SaludoTest {

    @Test
    void validarSaludos(){

        assertEquals("Hola, Carlos",Saludo.saludo("Carlos"));
        assertEquals("Hola, Maria",Saludo.saludo("Maria"));
        assertEquals("Hola, Pedro",Saludo.saludo("Pedro"));

    }
}
