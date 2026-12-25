package repaso;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio29 {

    public static void main(String[] args){

        List<Producto> productos = new ArrayList<>();

        Producto producto1 = new Producto("Papel higienico x12", 140);
        Producto producto2 = new Producto("Bolsa plastica basura X12", 100);
        Producto producto3 = new Producto("Escoba", 102);
        Producto producto4 = new Producto("Trapeador", 120);
        Producto producto5 = new Producto("Recogedor" , 80);

        productos.add(producto1);
        productos.add(producto2);
        productos.add(producto3);
        productos.add(producto4);
        productos.add(producto5);

        productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .map(p -> p.getNombre())
                .sorted()
                .forEach(System.out::println);

        Long cantidad =   productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .count();

        System.out.println("cantidad: "+ cantidad);

}}
