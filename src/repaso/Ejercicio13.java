package repaso;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio13 {
    public static void main (String[] args){


        Scanner scanner = new Scanner(System.in);

        try{
            System.out.println("Ingrese edad: ");
            int edad = scanner.nextInt();

            if(edad<0){
                System.out.println("La edad no puede ser negativa");
            }else{
                System.out.println("Edad: "+ edad);
            }


        scanner.close();} catch (InputMismatchException e){
            System.out.println("Tipo de dato invalido, se requiere de un numero");
        }

        System.out.println("Programa finalizado");
    }
}
