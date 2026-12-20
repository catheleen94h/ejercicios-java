package repaso;

import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String [] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el primero numero: ");
        int num1 = scanner.nextInt();
        System.out.println("Ingrese el segundo numero");
        int num2 = scanner.nextInt();

        scanner.close();

        try{
            int resultado = num1/num2;
            System.out.println("Resultado: "+num1+"/"+num2+" = "+ resultado);

        }catch (ArithmeticException e){
            System.out.println("No se puede dividir por cero.");
        }

        System.out.println("Programa finalizado.");

    }

}
