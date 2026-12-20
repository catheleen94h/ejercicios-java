package repaso;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Ejercicio7 {
    public static void main (String[] args){

        List<String> productos = new ArrayList<>();
        productos.add("Manzana");
        productos.add("Pera");
        productos.add("Banano");
        productos.add("uvas");
        productos.add("queso");
        productos.add("Leche condensada");
        productos.add("Leche");

       Iterator<String> iterator = productos.iterator();

       System.out.println("Cantidad: "+ productos.size());
        while (iterator.hasNext()) {

            String producto = iterator.next();

            System.out.println(producto);


            if (producto.equalsIgnoreCase("Leche")) {
                iterator.remove();
            }
        }

        System.out.println("Cantidad: "+ productos.size());
        System.out.println(productos);

    }
}
