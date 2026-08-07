package utng.gtid.rjqc;

import java.sql.SQLException;
import java.util.List;

public interface ProductoDAO {
    void insertar(Producto producto) throws SQLException;
    List<Producto> listar() throws SQLException;
    void actualizar(Producto producto) throws SQLException;
    void eliminar(int id) throws SQLException;
}