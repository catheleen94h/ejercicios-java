package repaso;

import java.util.List;
import java.util.Optional;

public class Ejercicio26 {
    public static void main(String[] args){

        List<Integer> numeros = List.of(5, 10, 15, 20, 25, 30);

       Optional<Integer> num = numeros.stream()
                .filter(n -> n > 18)
                .findFirst();

        System.out.println("Numero: "+ num.get());
    }
}
