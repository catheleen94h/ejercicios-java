package JUnit.Ejercicio8;

public class Correo {

    public static boolean esCorreoValido(String correo){
        return correo.contains("@")&&correo.contains(".");
    }

}
