package nivel_3.Proyecto_final_n3.Test;

import nivel_3.Proyecto_final_n3.Producto;
import nivel_3.Proyecto_final_n3.Tienda;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class TiendaTest {


    @Test
    void registroDeProducto(){

        Tienda tienda = crearTiendaConProducto();
        assertNotNull(tienda.obtenerProducto(1));
    }

    @Test
    void registroDeProductoConPrecioNegativo(){
        Tienda tienda = new Tienda();

        assertThrows(IllegalArgumentException.class, ()->{
            Producto producto1 = new Producto(100,"Mantequilla",-2000,100);
            tienda.registrarProducto(producto1);
        });
    }

    @Test
    void registroDeProductoConCantidadNegativa(){
        Tienda tienda = new Tienda();

        assertThrows(IllegalArgumentException.class, ()->{
            Producto producto1 = new Producto(100,"Mantequilla",2000,-1);
            tienda.registrarProducto(producto1);
        });
    }


    @Test
    void verInformacionProducto() {
        PrintStream consolaOriginal = System.out;
        try {
            Tienda tienda = crearTiendaConProducto();

            ByteArrayOutputStream salida = new ByteArrayOutputStream();
            System.setOut(new PrintStream(salida));

            tienda.mostrarProductos();

            String resultado = salida.toString();

            assertTrue(resultado.contains("ID: 1"));
            assertTrue(resultado.contains("Producto: Teclado"));
            assertTrue(resultado.contains("Precio: $50000.0"));
            assertTrue(resultado.contains("Cantidad: 3"));
        }finally {
            System.setOut(consolaOriginal);
        }

    }

    @Test
    void buscarPorID (){
        PrintStream consolaOriginal = System.out;
        try {
            Tienda tienda = crearTiendaConProducto();
            ByteArrayOutputStream salida = new ByteArrayOutputStream();
            System.setOut(new PrintStream(salida));

            tienda.buscarProducto(1);

            String resultado = salida.toString();
            assertTrue(resultado.contains("ID: 1"));
            assertTrue(resultado.contains("Producto: Teclado"));
            assertTrue(resultado.contains("Precio: $50000.0"));
            assertTrue(resultado.contains("Cantidad: 3"));
        }finally{
            System.setOut(consolaOriginal);}
    }

    @Test
    void buscarIDinexistente(){
        Tienda tienda = crearTiendaConProducto();

        assertThrows(IllegalArgumentException.class, ()-> {
            tienda.buscarProducto(100);});
    }

    @Test
    void eliminarProductoconID(){
        Tienda tienda = crearTiendaConProducto();
        assertNotNull(tienda.obtenerProducto(1));

        tienda.eliminarProducto(1);
        assertNull(tienda.obtenerProducto(1));

        assertThrows(IllegalArgumentException.class, ()->{
            tienda.eliminarProducto(1);});
    }

    @Test
    void eliminarProductoConIDInexistente(){
        Tienda tienda = new Tienda();
         assertThrows(IllegalArgumentException.class, ()->{
             tienda.eliminarProducto(100);});
    }

    @Test
    void actualizarProducto(){
        PrintStream consolaOriginal = System.out;
        try {
            Tienda tienda = crearTiendaConProducto();

            tienda.actualizarProducto(2, "Mouse inhalambrico", 25000, 15);

            ByteArrayOutputStream salida = new ByteArrayOutputStream();
            System.setOut(new PrintStream(salida));

            tienda.buscarProducto(2);

            String resultado = salida.toString();
            assertTrue(resultado.contains("ID: 2"));
            assertTrue(resultado.contains("Producto: Mouse inhalambrico"));
            assertTrue(resultado.contains("Precio: $25000.0"));
            assertTrue(resultado.contains("Cantidad: 15"));
        }
        finally {
            System.setOut(consolaOriginal);
        }

    }

    @Test
    void actualizarProductoPrecioNegativo(){
        Tienda tienda = crearTiendaConProducto();

        assertThrows(IllegalArgumentException.class, () -> {
            tienda.actualizarProducto(2, "Mouse inhalambrico", -25000,15);
        });

    }

    @Test
    void actualizarProductoCantidadNegativa(){
        Tienda tienda = crearTiendaConProducto();

        assertThrows(IllegalArgumentException.class, () -> {
            tienda.actualizarProducto(2, "Mouse inhalambrico", 25000,-15);
        });

    }

    @Test
    void calcularInventario(){
        Tienda tienda = crearTiendaConProducto();
         double esperado = (50000*3)+(10000*15)+(80000*40);
        assertEquals(esperado,  tienda.calcularInventario());
    }

    @Test
    void productosBajoDeInventario() {
        PrintStream consolaOriginal = System.out;

        try {
            Tienda tienda = crearTiendaConProducto();

            ByteArrayOutputStream salida = new ByteArrayOutputStream();
            System.setOut(new PrintStream(salida));

            tienda.productosConBajoInventario();

            String resultado = salida.toString();

            assertTrue(resultado.contains("ID: 1"));
            assertTrue(resultado.contains("Producto: Teclado"));
            assertTrue(resultado.contains("Precio: $50000.0"));
            assertTrue(resultado.contains("Cantidad: 3"));

        } finally {
            System.setOut(consolaOriginal);
        }
    }


    @Test
    void numeroDeProductos(){
        Tienda tienda = crearTiendaConProducto();
        assertEquals(3,tienda.contarProductos());
    }


    private Tienda crearTiendaConProducto() {
        Tienda tienda = new Tienda();
        Producto producto = new Producto(1, "Teclado", 50000, 3);
        tienda.registrarProducto(producto);
        Producto producto1 = new Producto(2, "Mouse", 10000, 15);
        tienda.registrarProducto(producto1);
        Producto producto2 = new Producto(3, "Audifonos", 80000, 40);
        tienda.registrarProducto(producto2);

        return tienda;
    }


}
