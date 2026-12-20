package repaso;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio6 {
    public static void main (String [] args){
        boolean encontrado = false;
        List<String> productos = new ArrayList<>();

        productos.add("Manzana");
        productos.add("Pera");
        productos.add("Banano");
        productos.add("uvas");
        productos.add("queso");
        productos.add("Leche condensada");

        String productoBuscar = "Banano";

        System.out.println(productos);

        for(String producto :productos){
            if (producto.equalsIgnoreCase(productoBuscar)) {
                encontrado = true;
                System.out.println(productoBuscar + " Producto encontrado");
            }
        }

        if(encontrado){
            productos.remove(productoBuscar);
        } else {
            System.out.println("Producto no encontrado");
        }

        System.out.println(productos);

    }

}
