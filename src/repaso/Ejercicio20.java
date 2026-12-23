package repaso;

import java.util.Scanner;

public class Ejercicio20 {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);

        try{
            System.out.println("Ingrese el precio: ");
            double precio = scanner.nextDouble();
            System.out.println("Ingrese la cantidad del producto: ");
            int cantidad = scanner.nextInt();

            double resultado = calculatTotal(precio,cantidad);
            System.out.println("Valor a pagar: " + resultado);

        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        scanner.close();

    }

    public static double calculatTotal(double precio, int cantidad) throws Exception {
        if((precio<=0)&&(cantidad <=0)){
            throw new Exception("el precio y la cantidad deben ser mayores a 0");
        }else if(precio<=0){
            throw new Exception("el precio debe ser mayor a 0");
        }else if (cantidad <=0){
            throw new Exception("La cantidad debe ser mayor a 0");
        }else{
            return cantidad*precio;
        }
    }

}
