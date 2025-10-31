package empresa.inventario.modelo.recursos.modelo;

public class Empleado {
    private String nombreCompleto;
    private String cedula;
    private double salarioMensual;
    private int añosAntiguedad;
    private boolean esGerente;

    public Empleado(String nombreCompleto, String cedula, double salarioMensual,
                    int añosAntiguedad, boolean esGerente) {
        setNombreCompleto(nombreCompleto);
        setCedula(cedula);
        setSalarioMensual(salarioMensual);
        setAñosAntiguedad(añosAntiguedad);
        this.esGerente = esGerente;
    }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty())
            throw new IllegalArgumentException("Nombre no puede estar vacío");
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) {
        if (cedula == null || !cedula.matches("\\d{10}"))
            throw new IllegalArgumentException("Cédula debe tener 10 dígitos");
        this.cedula = cedula;
    }

    public double getSalarioMensual() { return salarioMensual; }
    public void setSalarioMensual(double salarioMensual) {
        if (salarioMensual < 500.0)
            throw new IllegalArgumentException("Salario mensual no puede ser menor a 500");
        this.salarioMensual = salarioMensual;
    }

    public int getAñosAntiguedad() { return añosAntiguedad; }
    public void setAñosAntiguedad(int añosAntiguedad) {
        if (añosAntiguedad < 0) throw new IllegalArgumentException("Años de antigüedad no puede ser negativo");
        this.añosAntiguedad = añosAntiguedad;
    }

    public boolean isEsGerente() { return esGerente; }
    public void setEsGerente(boolean esGerente) { this.esGerente = esGerente; }

    public boolean puedeRecibirBonificacion() {
        return (salarioMensual < 3000.0) || (añosAntiguedad >= 5);
    }

    public double calcularBonificacion() {
        return salarioMensual * 0.10;
    }

    public double calcularBonificacion(double extra) {
        return calcularBonificacion() + extra;
    }

    public void generarResultado() {
        if (puedeRecibirBonificacion()) {
            System.out.println("Resultado: Bonificación aprobada.");
            System.out.println("Bonificación mensual: " + calcularBonificacion());
        } else {
            System.out.println("Resultado: Bonificación no aprobada.");
            System.out.println("Motivo: No cumple criterios de salario o antigüedad.");
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + nombreCompleto + "\n" +
                "Cédula: " + cedula + "\n" +
                "Salario mensual: " + salarioMensual + "\n" +
                "Años de antigüedad: " + añosAntiguedad + "\n" +
                "Es gerente: " + esGerente;
    }

    public static void mostrarReglasBonificacion() {
        System.out.println("Reglas de bonificación:");
        System.out.println("- Salario >= 500.");
        System.out.println("- Recibe bonificación si salario < 3000 o antigüedad >= 5 años.");
        System.out.println("- Bonificación base: 10% del salario. Se puede agregar extra por sobrecarga.");
    }
}
