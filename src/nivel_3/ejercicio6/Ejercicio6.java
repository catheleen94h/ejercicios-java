package nivel_3.ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args){

        try {

            Scanner scanner = new Scanner(System.in);
            System.out.print("Ingrese precio: ");
            double precio = scanner.nextDouble();

            validarPrecio(precio);

            scanner.close();

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }




    }
    public static void validarPrecio(double precio){
        if(precio<=0){
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }
        System.out.println("Precio registrado correctamente");
    }
}
