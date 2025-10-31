import ec.gob.beca.modelo.SolicitanteBeca;
import java.util.Scanner;

public class MainBeca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su nombre completo: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese su cédula: ");
        String cedula = sc.nextLine();
        System.out.print("Ingrese su promedio: ");
        double promedio = sc.nextDouble();
        System.out.print("Ingrese sus ingresos familiares: ");
        double ingresos = sc.nextDouble();
        System.out.print("¿Tiene recomendación? (true/false): ");
        boolean rec = sc.nextBoolean();

        try {
            SolicitanteBeca s = new SolicitanteBeca(nombre, cedula, promedio, ingresos, rec);
            System.out.println("\nDatos del solicitante:");
            System.out.println(s.toString());
            s.generarResultado();
            System.out.println("Horas de estudio recomendadas: " + s.calcularHorasEstudio());
            System.out.println("Horas de estudio con extra 5: " + s.calcularHorasEstudio(5));
        } catch (IllegalArgumentException ex) {
            System.err.println("Error: " + ex.getMessage());
        } finally {
            sc.close();
        }
    }
}

