package repaso;

import java.util.List;
import java.util.stream.Collectors;


public class Ejercicio28 {
    public static void main(String[] args){

        List<Integer> numeros = List.of(5, 10, 15, 20, 25, 30);

        List<Integer> filtrados = numeros.stream()
                    .filter(n -> n >15)
                    .collect(Collectors.toList());


        System.out.println(filtrados);
    }
}
