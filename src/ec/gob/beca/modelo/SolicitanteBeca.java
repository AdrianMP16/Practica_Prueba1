package ec.gob.beca.modelo;

public class SolicitanteBeca {
    private String nombreCompleto;
    private String cedula;
    private double promedio;
    private double ingresosFamiliares;
    private boolean tieneRecomendacion;

    public SolicitanteBeca(String nombreCompleto, String cedula, double promedio,
                           double ingresosFamiliares, boolean tieneRecomendacion) {
        setNombreCompleto(nombreCompleto);
        setCedula(cedula);
        setPromedio(promedio);
        setIngresosFamiliares(ingresosFamiliares);
        this.tieneRecomendacion = tieneRecomendacion;
    }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre no puede estar vacío");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) {
        if (cedula == null || !cedula.matches("\\d{10}")) {
            throw new IllegalArgumentException("Cédula debe tener 10 dígitos");
        }
        this.cedula = cedula;
    }

    public double getPromedio() { return promedio; }
    public void setPromedio(double promedio) {
        if (promedio < 0.0 || promedio > 10.0) {
            throw new IllegalArgumentException("Promedio debe estar entre 0.0 y 10.0");
        }
        this.promedio = promedio;
    }

    public double getIngresosFamiliares() { return ingresosFamiliares; }
    public void setIngresosFamiliares(double ingresosFamiliares) {
        if (ingresosFamiliares < 0) {
            throw new IllegalArgumentException("Ingresos familiares no puede ser negativo");
        }
        this.ingresosFamiliares = ingresosFamiliares;
    }

    public boolean isTieneRecomendacion() { return tieneRecomendacion; }
    public void setTieneRecomendacion(boolean tieneRecomendacion) {
        this.tieneRecomendacion = tieneRecomendacion;
    }


    public boolean becaAprobada() {
        if (promedio >= 9.0 && ingresosFamiliares <= 1000.0) return true;
        if (promedio >= 8.5 && tieneRecomendacion) return true;
        return false;
    }

    public void generarResultado() {
        System.out.println("Resultado: " + (becaAprobada() ? "Beca aprobada." : "Beca rechazada."));
        if (!becaAprobada()) {
            System.out.print("Motivos: ");
            if (promedio < 8.5) System.out.print("Promedio insuficiente. ");
            if (promedio >= 8.5 && promedio < 9.0 && !tieneRecomendacion) System.out.print("Falta recomendación. ");
            if (ingresosFamiliares > 1000.0 && promedio < 9.0) System.out.print("Ingresos familiares altos para la primera regla. ");
            System.out.println();
        }
    }

    @Override //Fuerza el compilador para que sobreescriba un metodo de una clase padre
    public String toString() {
        return "Nombre: " + nombreCompleto + "\n" +
                "Cédula: " + cedula + "\n" +
                "Promedio: " + promedio + "\n" +
                "Ingresos familiares: " + ingresosFamiliares + "\n" +
                "Tiene recomendación: " + tieneRecomendacion;
    }

    public static void mostrarReglasBeca() {
        System.out.println("Reglas de la beca:");
        System.out.println("1) Promedio >= 9.0 y ingresos familiares <= 1000 -> aprobado.");
        System.out.println("2) O promedio >= 8.5 y tener recomendación -> aprobado.");
    }


    public int calcularHorasEstudio() {
        if (promedio >= 9.0) return 20;
        if (promedio >= 8.0) return 15;
        return 10;
    }


    public int calcularHorasEstudio(int extra) {
        return calcularHorasEstudio() + extra;
    }
}

