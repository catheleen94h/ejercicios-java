package repaso;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el nombre del producto: ");
        String nombre = scanner.nextLine();

        System.out.println("Ingrese el precio: ");
        double precio = scanner.nextDouble();

        System.out.println("Ingresa la cantidad: ");
        int cantidad = scanner.nextInt();

        scanner.close();

        double valorTotal = precio * cantidad;

        String mensaje = valorTotal>= 50000 ? "Compra Mayorista" : "Compra Normal";

        System.out.println("producto: " + nombre);
        System.out.println("Total: "+ valorTotal);
        System.out.println(mensaje);



    }
}
