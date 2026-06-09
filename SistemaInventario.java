import java.util.ArrayList;
import java.util.Scanner;

class Producto {
    private int id;
    private String nombre;
    private int stock;
    private double price;

    public Producto(int id, String nombre, int stock, double price) {
        this.id = id;
        this.nombre = nombre;
        this.stock = stock;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public double getPrice() {
        return price;
    }

    public void setStock(int stock){
        this.stock = stock;
    }

    public void mostrarInfo() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Stock: " + stock);
        System.out.println("Precio: " + price);
        System.out.println("----------------------");
    }
}

public class SistemaInventario{

    static ArrayList<Producto> inventario = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int option;

        do{
            System.out.println("\n===== SISTEMA DE INVENTARIO =====");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Actualizar stock");
            System.out.println("5. Eliminar producto");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    registrarProducto();
                    break;
                case 2:
                    mostrarProductos();
                    break;
                case 3:
                    buscarProducto();
                    break;
                case 4:
                    actualizarStock();
                    break;
                case 5:
                    eliminarProducto();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while(option != 0);
    }
    public static void registrarProducto() {
        System.out.print("ID: ");
        int id = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Stock: ");
        int stock = scanner.nextInt();

        System.out.print("Precio: ");
        double precio = scanner.nextDouble();

        inventario.add(new Producto(id, nombre, stock, precio));
        System.out.println("Producto registrado correctamente.");

    }

    public static void mostrarProductos() {

        if (inventario.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        for (Producto producto : inventario) {
            producto.mostrarInfo();
        }
    }

    public static void buscarProducto() {

        System.out.print("Ingrese ID del producto: ");
        int id = scanner.nextInt();

        for (Producto producto : inventario) {

            if (producto.getId() == id) {
                producto.mostrarInfo();
                return;
            }
        }

        System.out.println("Producto no encontrado.");
    }

    public static void actualizarStock() {

        System.out.print("Ingrese ID del producto: ");
        int id = scanner.nextInt();

        for (Producto producto : inventario) {

            if (producto.getId() == id) {

                System.out.print("Nuevo stock: ");
                int nuevoStock = scanner.nextInt();

                producto.setStock(nuevoStock);

                System.out.println("Stock actualizado.");
                return;
            }
        }

        System.out.println("Producto no encontrado.");
    }

    public static void eliminarProducto() {

        System.out.print("Ingrese ID del producto: ");
        int id = scanner.nextInt();

        for (int i = 0; i < inventario.size(); i++) {

            if (inventario.get(i).getId() == id) {

                inventario.remove(i);

                System.out.println("Producto eliminado.");
                return;
            }
        }

        System.out.println("Producto no encontrado.");
    }

}