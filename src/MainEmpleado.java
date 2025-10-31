import empresa.inventario.modelo.recursos.modelo.Empleado;
import java.util.Scanner;

public class MainEmpleado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese nombre del empleado: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese cédula: ");
        String cedula = sc.nextLine();
        System.out.print("Ingrese salario mensual: ");
        double salario = sc.nextDouble();
        System.out.print("Ingrese años de antigüedad: ");
        int años = sc.nextInt();
        System.out.print("¿Es gerente? (true/false): ");
        boolean gerente = sc.nextBoolean();

        try {
            Empleado e = new Empleado(nombre, cedula, salario, años, gerente);
            System.out.println("\nDatos del empleado:");
            System.out.println(e.toString());
            e.generarResultado();
            System.out.println("Bonificación con extra 50: " + e.calcularBonificacion(50.0));
        } catch (IllegalArgumentException ex) {
            System.err.println("Error: " + ex.getMessage());
        } finally {
            sc.close();
        }
    }
}
