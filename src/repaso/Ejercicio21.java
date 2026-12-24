package repaso;

import java.util.List;

public class Ejercicio21 {
    public static void main (String[] args){

        List<Integer> numeros = List.of(3,5,8,10,12,15);
        numeros.stream()
                .filter(n -> n>2)
                .map(n -> n*2)
                .forEach(System.out::println);

    }
}
