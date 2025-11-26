package Modelo;

/**
 * 
 * @author jesus
 */

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author jesus
 */
public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/control_vet";
    private static final String USER = "root";
    private static final String PASS = "ControlVet_Chikytos25";

    public static Connection conectar() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexión exitosa");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return con;
    }
}
