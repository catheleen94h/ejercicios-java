package nivel_3.Proyecto_final_n3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        int id;
        String nombre;
        double precio;
        int cantidad;
        int num = 1;
        Scanner scanner = new Scanner(System.in);

        Tienda tienda = new Tienda();

        while(num!=0) {
            try {

                menu();
                int seleccion = scanner.nextInt();

                switch (seleccion) {
                    case 0:
                        num = 0;
                        break;
                    case 1:
                        System.out.println("Ingrese el ID:");
                        id = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println("Ingrese el nombre:");
                        nombre = scanner.nextLine();

                        System.out.println("Ingrese el precio:");
                        precio = scanner.nextDouble();

                        System.out.println("Ingrese la cantidad:");
                        cantidad = scanner.nextInt();

                        Producto producto = new Producto(id,nombre,precio,cantidad);

                        tienda.registrarProducto(producto);

                        break;
                    case 2:
                        tienda.mostrarProductos();
                        break;
                    case 3:
                        System.out.println("Ingrese el ID:");
                        id = scanner.nextInt();
                        scanner.nextLine();
                        tienda.buscarProducto(id);
                        break;
                    case 4:
                        System.out.println("Ingrese el ID:");
                        id = scanner.nextInt();
                        tienda.eliminarProducto(id);
                        break;
                    case 5:
                        System.out.println("Ingrese el ID:");
                        id = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println("Ingrese el nombre:");
                        nombre = scanner.nextLine();

                        System.out.println("Ingrese el precio:");
                        precio = scanner.nextDouble();

                        System.out.println("Ingrese la cantidad:");
                        cantidad = scanner.nextInt();

                        tienda.actualizarProducto(id, nombre,precio, cantidad);
                        break;
                    case 6:
                        System.out.println("Valor total del inventario: $" + tienda.calcularInventario());
                        break;
                    case 7:
                        tienda.productosConBajoInventario();
                        break;
                    case 8:
                        System.out.println("Cantidad de productos: " + tienda.contarProductos());
                        break;
                    default:
                        System.out.println("Opción inválida");
                        break;


                }


            } catch (InputMismatchException e) {
                System.out.println("Tipo de dato erroneo, se pespera un número");
                scanner.nextLine();
            }catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }


        scanner.close();


    }
        public static void menu(){
            System.out.println();
            System.out.println( "===== SISTEMA DE GESTIÓN DE PRODUCTOS =====");
            System.out.println();
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Buscar producto por ID");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Actualizar producto");
            System.out.println("6. Calcular valor del inventario");
            System.out.println("7. Mostrar productos con bajo inventario");
            System.out.println("8. Contar productos");
            System.out.println("0. Salir");
            System.out.println("============================================");
            System.out.println("Seleccione una opción: ");

        }





}
