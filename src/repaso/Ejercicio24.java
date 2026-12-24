package repaso;

import java.util.List;

public class Ejercicio24 {
    public static void main(String[] args){

        List<Integer> numeros = List.of(5, 10, 5, 20, 10, 30, 20, 40);

        numeros.stream()
                .distinct()
                .forEach(System.out::println);

    }
}
