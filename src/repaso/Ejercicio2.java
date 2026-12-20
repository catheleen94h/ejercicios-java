package repaso;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args){
        int numerosIngresados=0;
        int num = 1;
        int total = 0;

        Scanner scanner = new Scanner(System.in);

        while(num!=0){

            System.out.println("Ingrese un numero para sumar, 0 para mostrar resultado");
            num = scanner.nextInt();

            if(num!=0){
            numerosIngresados++;
            total +=num;}

        }

        System.out.println("El resultado es: "+ total);
        System.out.println("Cantidad numeros ingresados: "+ numerosIngresados);

        scanner.close();





    }
}
