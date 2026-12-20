package nivel_3.ejercicio7;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio7 {
    public static void main(String[]args){

    List<Producto> productos = new ArrayList<>();

    Producto producto0 = new Producto("Panela",2000);
    Producto producto1 = new Producto("Arroz", 3500);
    Producto producto2 = new Producto("Café", 12000);
    Producto producto3 = new Producto("Leche", 4200);
    Producto producto4 = new Producto("Aceite", 9500);
    Producto producto5 = new Producto("Azúcar", 3800);

    productos.add(producto0);
    productos.add(producto1);
    productos.add(producto2);
    productos.add(producto3);
    productos.add(producto4);
    productos.add(producto5);

    boolean encontrado = false;

        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase("mango")) {
                p.mostrarInformacion();
                encontrado = true;
            }
        }

        if(!encontrado){
            System.out.println("Producto no encontrado");
        }

    }
}
