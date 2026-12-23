package repaso;

import java.util.Scanner;

public class Ejercicio19 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Ingresa un número positivo: ");
            int num = scanner.nextInt();

            validarNumero(num);

        }catch (Exception e){
            System.out.println(e.getMessage());

        }finally {
            System.out.println("Número validado");
        }

        scanner.close();

    }
    public static void validarNumero(int numero) throws Exception{
        if(numero<0){
            throw new Exception("El número debe ser positivo.");
        }else{
            System.out.println("Número válido.");
        }
    }

}
