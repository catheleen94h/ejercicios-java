package nivel_3.Proyecto_final_n3;

import java.util.*;

public class Tienda {

    List<Producto> productos = new ArrayList<>();

    Map<Integer, Producto> consultarProductos = new HashMap<>();


    public void registrarProducto(Producto producto){

            if(consultarProductos.containsKey(producto.getId())){
                throw new IllegalArgumentException("El ID ya existe");
            }else if(producto.getPrecio()<0){
                throw new IllegalArgumentException("El precio debe ser positivo");
            }else if( producto.getCantidad()<0){
                throw new IllegalArgumentException("La cantidad debe ser positiva");
            }else{
                productos.add(producto);
                consultarProductos.put(producto.getId(), producto);
            }
    }

    public void mostrarProductos(){
        productos.stream()
                .forEach(p -> p.mostrarInformacion());

    }

    public void buscarProducto(int id){

        if(consultarProductos.get(id) == null){
            throw new IllegalArgumentException("El Id de producto no existe");
        }else {
            Producto producto = consultarProductos.get(id);
            producto.mostrarInformacion();
        }
    }

    public void eliminarProducto(int id){

        if(consultarProductos.get(id) != null){
            Producto producto = consultarProductos.get(id);
            consultarProductos.remove(id);
            productos.remove(producto);
        }else{
            throw new IllegalArgumentException("El producto no existe");
        }
   }

   public void actualizarProducto(int id, String nombre, double precio, int cantidad){
       if(consultarProductos.get(id) != null){

             if(precio<0){
               throw new IllegalArgumentException("El precio debe ser positivo");
           }else if(cantidad<0){
               throw new IllegalArgumentException("La cantidad debe ser positiva");
           }else{
                 Producto producto = consultarProductos.get(id);
                   producto.setNombre(nombre);
                   producto.setCantidad(cantidad);
                   producto.setPrecio(precio);
           }
       } else{
           throw new IllegalArgumentException("El producto no existe");
       }
   }

   public double calcularInventario(){
       return productos.stream()
                .mapToDouble(p ->p.getPrecio()*p.getCantidad())
               .sum();
   }

   public void productosConBajoInventario(){
        productos.stream()
                .filter(p -> p.getCantidad()<=5)
                .forEach(p -> p.mostrarInformacion());
   }

   public long contarProductos(){
        return productos.stream()
                        .count();
   }

    public Producto obtenerProducto(int id) {
        return consultarProductos.get(id);
    }

}

