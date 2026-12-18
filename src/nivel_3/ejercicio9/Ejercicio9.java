package nivel_3.ejercicio9;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio9 {
    public static void main(String[] args){

        List<String> productos = new ArrayList<>();

        productos.add("Manzana");
        productos.add("Leche");
        productos.add("Pescado");
        productos.add("Carne molida");
        productos.add("Costilla ahumada");

        System.out.println("Lista inicial: ");
        for(String pro: productos) {
            System.out.println(pro);
        }

        System.out.println();
        productos.add("Paquete de arroz");

        productos.remove(2);

        System.out.println("Lista final: ");
        for(String pro: productos) {
            System.out.println(pro);
        }

        System.out.println();
        System.out.println("Cantidad de productos: "+ productos.size());

    }
}
