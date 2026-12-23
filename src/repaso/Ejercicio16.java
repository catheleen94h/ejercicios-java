package repaso;

import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Ingrese un numero entero: ");
            int num1 = scanner.nextInt();
            System.out.println("Ingrese otro numero entero: ");
            int num2 = scanner.nextInt();

            int division = num1 / num2;
            System.out.println("Resultado: " + division);


        }catch (ArithmeticException e){
            System.out.println("No se puede dividir por cero");

        }finally {
            System.out.println("Operación finalizada.");
        }

        scanner.close();
        System.out.println("Programa terminado");
    }
}
