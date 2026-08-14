package utng.gtid.rjqc;

import java.sql.SQLException;
import java.util.List;

public class ProductoService {
    private ProductoDAO productoDAO = new ProductoDAOImpl();

    public void registrarProducto(String nombre, double precio) {
        try {
            Producto p = new Producto();
            p.setNombre(nombre);
            p.setPrecio(precio);
            productoDAO.insertar(p);
            System.out.println("Producto registrado con éxito: " + nombre);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Producto> obtenerProductos() {
        try {
            return productoDAO.listar();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}