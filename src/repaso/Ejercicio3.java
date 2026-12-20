package repaso;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese nota 1: ");
        double nota1 = scanner.nextDouble();

        System.out.println("Ingrese nota 2: ");
        double nota2 = scanner.nextDouble();

        System.out.println("Ingrese nota 3: ");
        double nota3 = scanner.nextDouble();

        scanner.close();

        double promedio = calcularPromedio(nota1,nota2,nota3);
        String msj = promedio>=3.0 ? "aprobó" : "reprobó";

        System.out.println("Promedio de notas: "+ promedio);
        System.out.println(msj);
    }

    public static double calcularPromedio(double nota1, double nota2, double nota3){
        double promedio = (nota1+nota2+nota3)/3;
        return promedio;
    }

}
