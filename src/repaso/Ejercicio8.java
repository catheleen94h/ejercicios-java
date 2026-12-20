package repaso;

import java.util.HashMap;
import java.util.Map;

public class Ejercicio8 {
    public static void main (String[] args){

        Map<String, String> usuarios = new HashMap<>();

        usuarios.put("Mario","Mario@gmail.com");
        usuarios.put("Mariana","Mariana@gmail.com");
        usuarios.put("Maria","Maria@gmail.com");
        usuarios.put("Mariano","Mariano@gmail.com");
        usuarios.put("Marin","Marin@gmail.com");

        System.out.println( "Cantidad de usuarios: "+ usuarios.size());
        System.out.println("Correo de Mariana: " + usuarios.get("Mariana"));
        System.out.println("El usuario Pedro existe? "+usuarios.containsKey("Pedro"));


        String eliminado = usuarios.remove("Marin");

        if(eliminado != null){
            System.out.println("Marin: Eliminado");
        }

        System.out.println( "Cantidad de usuarios: "+ usuarios.size());
    }
}
