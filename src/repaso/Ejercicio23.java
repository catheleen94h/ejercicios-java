package repaso;

import java.util.List;

public class Ejercicio23 {
    public static void main(String[] args){

        List<Integer> numeros = List.of(15, 3, 20, 8, 1, 12);

        numeros.stream()
                .sorted()
                .forEach(System.out::println);

    }
}
