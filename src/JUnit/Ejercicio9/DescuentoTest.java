package JUnit.Ejercicio9;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DescuentoTest {

    @Test
    void precioMayorA100000(){
        assertEquals(135000, Descuento.calcularPrecioFinal(150000));
    }

    @Test
    void precioIgualA100000(){
        assertEquals(90000, Descuento.calcularPrecioFinal(100000));
    }
    @Test
    void precioMenorA100000(){
        assertEquals(80000, Descuento.calcularPrecioFinal(80000));
    }
}
