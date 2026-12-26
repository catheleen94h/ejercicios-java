package JUnit.Ejercicio4;

public class ValidarEdad {

    public static boolean esPositivo(int edad){
        if (edad>=0){
            return true;
        }else{
            throw new IllegalArgumentException("La edad debe ser positiva");
        }
    }

}
