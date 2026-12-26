package JUnit.Ejercicio9;

public class Descuento {

    public static double calcularPrecioFinal(double precio){

        if(precio>=100000){
            return precio*0.90;
        }else{
            return precio;
        }

    }

}
