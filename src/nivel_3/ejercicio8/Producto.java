package nivel_3.ejercicio8;

public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre,double precio){
        this.nombre = nombre;
        this.precio = precio;
    }


    //metodos
    public void mostrarInfo(String nombre, double precio){
        System.out.println("Nombre: "+ nombre +
                "\nPrecio: "+ precio);
        System.out.println();
    }

    public void nombres(){
        System.out.println("Producto: "+ nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
