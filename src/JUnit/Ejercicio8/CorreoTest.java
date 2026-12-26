package JUnit.Ejercicio8;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CorreoTest {

    @Test
    void correosValidos(){

        assertTrue(Correo.esCorreoValido("usuario@gmail.com"));
        assertTrue(Correo.esCorreoValido("carlos@hotmail.com"));
    }

    @Test
    void correosInvalidos(){

        assertFalse(Correo.esCorreoValido("usuariogmail.comm"));
        assertFalse(Correo.esCorreoValido("usuario@gmailcom"));
    }


}
