package repaso;

import java.util.List;

public class Ejercicio25 {
    public static void main(String[] args){

        List<Integer> numeros = List.of(10, 20, 30, 40, 50, 60);

        long cantidad = numeros.stream()
                               .filter(n -> n > 25)
                               .count();

        System.out.println("Cantidad: "+cantidad);
    }
}
