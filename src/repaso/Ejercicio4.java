package repaso;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Insert your age: ");
        int age = scanner.nextInt();

        scanner.close();

        String entry = validarEdad(age) ? "Puede ingresar": "No puede ingresar";

        System.out.println("Edad: "+ age);
        System.out.println("Ingreso: " + entry);

    }

    public static boolean validarEdad(int age){
        return age >= 18;
    }
}
