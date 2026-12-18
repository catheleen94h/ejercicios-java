package nivel_3.ejercicio8;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio8 {
    public static void main(String[]args){

    List<Producto> productos = new ArrayList<>();

    Producto producto1 = new Producto("Manzana",2500);
    Producto producto2 = new Producto("Paquete de manzanas", 20000);
    Producto producto3 = new Producto("Leche", 3000);
    Producto producto4 = new Producto("Aceite", 1200);
    Producto producto5 = new Producto("Café", 5000);
    Producto producto6 = new Producto("Azúcar", 2100);

    productos.add(producto1);
    productos.add(producto2);
    productos.add(producto3);
    productos.add(producto4);
    productos.add(producto5);
    productos.add(producto6);


        System.out.println("Lista de Productos: ");
        System.out.println();

        for(Producto pro : productos){
            pro.nombres();
        }

        System.out.println();
        System.out.println("Cantidad de productos: "  + productos.size());




    }




}
