package repaso;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio5 {
    public static void main (String [] args){

        List<String> productos = new ArrayList<>();

        productos.add("Manzana");
        productos.add("Pera");
        productos.add("Banano");
        productos.add("uvas");
        productos.add("Leche condensada");

        for(String pro : productos){
            System.out.println(pro);
        }
        System.out.println("cantidad de productos: "+ productos.size());
        productos.remove(2);
        System.out.println(productos);

    }
}
