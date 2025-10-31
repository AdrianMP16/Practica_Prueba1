import empresa.inventario.modelo.Producto;
import java.util.Scanner;

public class MainProducto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese nombre del producto: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese código del producto: ");
        String codigo = sc.nextLine();
        System.out.print("Ingrese precio: ");
        double precio = sc.nextDouble();
        System.out.print("Ingrese cantidad en stock: ");
        int cantidad = sc.nextInt();
        System.out.print("¿Es perecible? (true/false): ");
        boolean perecible = sc.nextBoolean();

        try {
            Producto p = new Producto(nombre, codigo, precio, cantidad, perecible);
            System.out.println();
            p.mostrarEstado();
            System.out.println("Valor total con descuento 10: " + p.calcularValorTotal(10.0));
        } catch (IllegalArgumentException ex) {
            System.err.println("Error: " + ex.getMessage());
        } finally {
            sc.close();
        }
    }
}

