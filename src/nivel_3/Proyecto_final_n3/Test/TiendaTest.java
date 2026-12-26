package nivel_3.Proyecto_final_n3.Test;

import nivel_3.Proyecto_final_n3.Producto;
import nivel_3.Proyecto_final_n3.Tienda;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TiendaTest {


    @Test
    void registroDeProducto(){
        Tienda tienda = new Tienda();
        Producto producto = new Producto(1, "Teclado", 50000, 3);
        tienda.registrarProducto(producto);
        assertNotNull(tienda.obtenerProducto(1));
    }




}
