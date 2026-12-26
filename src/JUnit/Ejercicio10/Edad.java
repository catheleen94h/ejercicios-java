package JUnit.Ejercicio10;

public class Edad {

    public static boolean validarEdad(int edad){
        if(edad<18){
            throw new IllegalArgumentException("Debe tener mas de 17 años");
        }else{
          return true;
        }
    }
}
