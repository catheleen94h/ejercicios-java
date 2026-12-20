package repaso;

public class Ejercicio10 {
    public static void main (String[] args){
        int num1 = 20;
        int num2 = 0;

        try{
            int resultado = num1 / num2 ;

        }catch (ArithmeticException e){
            System.out.println("Error: no se puede dividir entre cero.");
        }

        System.out.println("El programa continúa funcionando.");

    }
}
