package nivel_3.ejercicio5;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[]args){

        try {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Ingrese sun nombre: ");
            String nombre = scanner.nextLine();

            System.out.println("Ingrese su edad: ");
            int edad = scanner.nextInt();

            if (edad <= 0) { throw new IllegalArgumentException("La edad no puede ser negativa");
            } else{
                System.out.println("Nombre: "+ nombre);
                System.out.println("Edad: "+ edad);
            }


            scanner.close();

        }catch (IllegalArgumentException e){
            System.out.println("La edad debe ser mayor a 0");

        }catch (InputMismatchException e){
            System.out.println("El dato ingresado es invalido");
        }finally {
            System.out.println("Proceso de registro finalizado");
        }
    }
}
