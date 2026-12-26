package JUnit.Ejercicio3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ValidadorTest {

    @Test
    void contraseniaConDiezCaracteresEsValida (){
        assertTrue(Validador.validarContrasenia("ABCDEFGHIJ"));
    }

    @Test
    void contraseniaConOchoCaracteresEsValida (){
        assertTrue(Validador.validarContrasenia("ABCDEFGH"));
    }

    @Test
    void contraseniaConCincoCaracteresNoEsValida (){
        assertFalse(Validador.validarContrasenia("ABCDE"));
    }

    @Test
    void contraseniaVaciaNoEsValida (){
        assertFalse(Validador.validarContrasenia(""));
    }

}
