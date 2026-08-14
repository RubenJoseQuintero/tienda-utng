package utng.gtid.rjqc;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando aplicación Tienda UTNG...");
        
        ProductoDAO dao = new ProductoDAOImpl();
        ProductoService servicio = new ProductoService(dao);
        
        Producto p = new Producto();
        p.setCodigo("P002");
        p.setNombre("Laptop Gamer");
        p.setPrecio(18500.0);
        p.setStock(10);
        
        servicio.registrar(p);
        
        System.out.println("Demo ejecutado correctamente.");
    }
}