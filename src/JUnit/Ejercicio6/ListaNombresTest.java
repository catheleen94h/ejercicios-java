package JUnit.Ejercicio6;


import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ListaNombresTest {

    @Test
    void verificarDatosEnLista (){

        assertIterableEquals(
                List.of("Ana","Carlos","Pedro"),
                ListaNombres.lista()  );

    }

}
