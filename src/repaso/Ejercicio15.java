package repaso;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio15 {
    public static void main (String[] args){
        int num=0;
        Scanner scanner = new Scanner(System.in);

        while (num <= 0) {
            try {

                    System.out.println("Ingrese un entero positivo: ");
                    num = scanner.nextInt();
                    if (num <= 0) {
                        System.out.println("el numero ingresado debe ser positivo.");
                    } else {
                        System.out.println("El numero ingresado es: " + num);
                    }

            } catch (InputMismatchException e) {
                System.out.println("Tipo de dato ingresado invalido");
                scanner.nextLine();
            }

    }
        scanner.close();
        System.out.println("Programa finalizado.");


    }
}
