package nivel_3.ejercicio10;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio10 {
    public static void main(String[] args){
        List<String> productos = new ArrayList<>();
        String productoEliminar = "Manzana";
        boolean encontrado = false;

        productos.add("Manzana");
        productos.add("Leche");
        productos.add("Pescado");
        productos.add("Carne molida");
        productos.add("Costilla ahumada");
        productos.add("Paquete de arroz");

        System.out.println("==========================");
        System.out.println("    LISTA DE PRODUCTOS    ");
        System.out.println("==========================");
        System.out.println();
        for(String pro: productos) {
            System.out.println(pro);
        }
        System.out.println();

        for(String pro: productos) {
            if(productoEliminar.equalsIgnoreCase(pro)){
                encontrado=true;
            }}

            if(encontrado){
                productos.remove(productoEliminar);
                encontrado=false;
            }else{
                System.out.println("Producto no encontrado");  }

            System.out.println("==========================");
            System.out.println("     LISTA ACTUALIZADA    ");
            System.out.println("==========================");
            System.out.println();
            for(String prod: productos) {
                System.out.println(prod); }
            System.out.println();


        }






}
