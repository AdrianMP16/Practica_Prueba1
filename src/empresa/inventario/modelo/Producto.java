package empresa.inventario.modelo;

public class Producto {
    private String nombre;
    private String codigo;
    private double precio;
    private int cantidadStock;
    private boolean esPerecible;

    public Producto(String nombre, String codigo, double precio, int cantidadStock, boolean esPerecible) {
        setNombre(nombre);
        setCodigo(codigo);
        setPrecio(precio);
        setCantidadStock(cantidadStock);
        this.esPerecible = esPerecible;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("Nombre no puede estar vacío");
        this.nombre = nombre.trim();
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().length() < 5)
            throw new IllegalArgumentException("Código debe tener al menos 5 caracteres");
        this.codigo = codigo.trim();
    }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) {
        if (precio < 0) throw new IllegalArgumentException("Precio no puede ser negativo");
        this.precio = precio;
    }

    public int getCantidadStock() { return cantidadStock; }
    public void setCantidadStock(int cantidadStock) {
        if (cantidadStock < 0) throw new IllegalArgumentException("Cantidad en stock no puede ser negativa");
        this.cantidadStock = cantidadStock;
    }

    public boolean isEsPerecible() { return esPerecible; }
    public void setEsPerecible(boolean esPerecible) { this.esPerecible = esPerecible; }

    public boolean stockDisponible() {
        return cantidadStock > 0;
    }

    public void mostrarEstado() {
        System.out.println("Datos del producto:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Código: " + codigo);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad en stock: " + cantidadStock);
        System.out.println("Es perecible: " + esPerecible);
        System.out.println("Stock disponible: " + stockDisponible());
        System.out.println("Valor total: " + calcularValorTotal());
    }

    public static void mostrarReglasProducto() {
        System.out.println("Reglas de producto:");
        System.out.println("- Precio >= 0");
        System.out.println("- Cantidad en stock >= 0");
        System.out.println("- Código con longitud mínima 5");
    }

    public double calcularValorTotal() {
        return precio * cantidadStock;
    }


    public double calcularValorTotal(double descuento) {
        double total = calcularValorTotal();
        double totalConDesc = total - descuento;
        return (totalConDesc < 0) ? 0.0 : totalConDesc;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + "\n" +
                "Código: " + codigo + "\n" +
                "Precio: " + precio + "\n" +
                "Cantidad en stock: " + cantidadStock + "\n" +
                "Es perecible: " + esPerecible;
    }
}

