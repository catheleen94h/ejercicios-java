package repaso;

public class Usuario {
    String nombre;
    String correo;

    public Usuario(String nombre, String correo){
        this.nombre =nombre;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void mostrarInformacion(){
        System.out.println("Nombre: "+ nombre);
        System.out.println("Correo: "+ correo);
    }

}
