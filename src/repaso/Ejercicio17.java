package repaso;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio17 {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);

        try{
            System.out.println("Ingrese un número entero: ");
            int num = scanner.nextInt();

            int div = num / 2;
            System.out.println("Resultado: " + div);

        }catch (InputMismatchException e){
            System.out.println("Tipo de dato invalido, se esperaba un número entero.");

        }finally {
            System.out.println("Intento de operación finalizado");
        }

        scanner.close();
        System.out.println("Programa terminado");

    }
}
