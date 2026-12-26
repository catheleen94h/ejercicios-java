package JUnit.Ejercicio10;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EdadTest {

    @Test
    void mayoresDeEdadDevuelveTrue() {
        assertTrue(Edad.validarEdad(25));
        assertTrue(Edad.validarEdad(18));
    }

    @Test
    void menoresDeEdadDevuelveExcepcion() {
        assertThrows(IllegalArgumentException.class,()->{
           Edad.validarEdad(15);
        });

        assertThrows(IllegalArgumentException.class,()->{
            Edad.validarEdad(10);
        });
    }
}
