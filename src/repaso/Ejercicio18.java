package repaso;

import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        try{
            System.out.println("Ingrese su edad: ");
            int edad = scanner.nextInt();

            if(edad<18){
                throw new IllegalArgumentException("Debe ser mayor de edad.");
            }else{
                System.out.println("Acceso permitido");
            }
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Validación finalizada.");
        }


        scanner.close();


    }
}
