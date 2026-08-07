package utng.gtid.rjqc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private Connection conexion;

    public ConexionDB() {
        try {
            String url = "jdbc:postgresql://localhost:5432/utng_tienda";
            conexion = DriverManager.getConnection(url, "postgres", "Linux");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Connection getConexion() {
        return conexion;
    }
}