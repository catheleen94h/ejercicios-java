package JUnit.Ejercicio7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    Producto producto1 = new Producto("Teclado",85000.0);

    @Test
    void productoNodebeserNullDebeserTecladoYCostar85000(){
        assertNotNull(producto1);
        assertEquals(producto1.getNombre(),"Teclado");
        assertEquals(producto1.getPrecio(),85000.0);
    }


}
