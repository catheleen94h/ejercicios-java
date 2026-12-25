package repaso;

import java.util.List;

public class Ejercicio27 {
    public static void main(String[] args){

        List<Integer> numeros = List.of(5, 10, 15, 20, 25);

       boolean existe = numeros.stream()
                        .anyMatch(n -> n > 22);

        System.out.println("Existe algun número mayor 22: " + existe);
}}
