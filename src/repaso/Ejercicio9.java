package repaso;

import java.util.HashMap;
import java.util.Map;

public class Ejercicio9 {
    public static void main(String[] args){

        Map<String, Usuario> usuarios = new HashMap<>();

        Usuario usuario1 = new Usuario("Mario", "mario@gmail.com");
        Usuario usuario2 = new Usuario("Maria", "Maria@gmail.com");
        Usuario usuario3 = new Usuario("Marin", "Marin@gmail.com");

        usuarios.put("Mario",usuario1);
        usuarios.put("Maria",usuario2 );
        usuarios.put("Marin", usuario3);

        Usuario usuario = usuarios.get("Maria");
        usuario.mostrarInformacion();


        usuario1.mostrarInformacion();

        System.out.println("Existe el usuario 'Carlos': "+ usuarios.containsKey("Carlos"));
        usuarios.remove("Maria");
        System.out.println("Cantidad de usuarios: "+usuarios.size());

    }
}
