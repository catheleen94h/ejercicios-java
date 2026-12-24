package repaso;

import java.util.List;

public class Ejercicio22 {
    public static void main(String[] args){

        List<String> nombres = List.of("Martha","Diana", "ana","alice","vero","miguel");

        nombres.stream()
                .filter(n -> n.length()>5)
                .forEach(System.out::println);


    }
}
