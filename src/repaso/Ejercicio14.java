package repaso;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio14 {
    public static void main  (String[] args){

        Scanner scanner = new Scanner(System.in);

        try{
            System.out.println("Ingrese el nombre: ");
            String nombreProducto = scanner.nextLine();
            System.out.println("Ingrese el precio del producto: ");
            double precioProducto = scanner.nextDouble();
            System.out.println("Ingrese la cantidad: ");
            int cantidadProducto = scanner.nextInt();

            if(precioProducto<0){
                System.out.println("El precio ingresado no puede ser negativo.");
            } else if (cantidadProducto<0) {
                System.out.println("La cantidad no puede ser negativa");
            }else{
                double valorTotal = cantidadProducto * precioProducto;
                System.out.println("Valor a pagar: "+ valorTotal);
            }

            scanner.close();
        }catch (InputMismatchException e){
            System.out.println("Tipo de dato ingresado invalido");
        }

        System.out.println("Programa finalizado.");

    }
}
