package utng.gtid.rjqc;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando aplicación Tienda UTNG...");
        ProductoService servicio = new ProductoService();
        servicio.registrarProducto("Laptop Gamer", 18500.0);
        System.out.println("Demo ejecutado correctamente.");
    }
}