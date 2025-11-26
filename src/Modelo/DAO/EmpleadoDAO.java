package Modelo.DAO;

/**
 *
 * @author jesus
 */

import Modelo.Conexion;
import Modelo.Entidades.Empleado;
import Modelo.Entidades.Cargo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    // Registrar empleado
    public boolean registrar(Empleado emp) {
        String sql = "INSERT INTO empleado (idEmpleado, nombres, apellidos, DNI, telefono, cargo, salario, contraseña) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getIdEmpleado());
            ps.setString(2, emp.getNombres());
            ps.setString(3, emp.getApellidos());
            ps.setString(4, emp.getDni());
            ps.setString(5, emp.getTelefono());
            ps.setString(6, emp.getCargo().name());
            ps.setFloat(7, emp.getSalario());
            ps.setString(8, emp.getContraseña());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR al REGISTRAR EMPLEADO: " + e.getMessage());
            return false;
        }
    }

    // Actualizar empleado
    public boolean actualizar(Empleado emp) {
        String sql = "UPDATE empleado SET nombres=?, apellidos=?, DNI=?, telefono=?, "
                   + "cargo=?, salario=?, contraseña=? WHERE idEmpleado=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getNombres());
            ps.setString(2, emp.getApellidos());
            ps.setString(3, emp.getDni());
            ps.setString(4, emp.getTelefono());
            ps.setString(5, emp.getCargo().name());
            ps.setFloat(6, emp.getSalario());
            ps.setString(7, emp.getContraseña());
            ps.setString(8, emp.getIdEmpleado());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR al ACTUALIZAR EMPLEADO: " + e.getMessage());
            return false;
        }
    }

    // Eliminar empleado
    public boolean eliminar(String idEmpleado) {
        String sql = "DELETE FROM empleado WHERE idEmpleado=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, idEmpleado);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR al ELIMINAR EMPLEADO: " + e.getMessage());
            return false;
        }
    }

    // Buscar por ID
    public Empleado buscarPorID(String id) {
        String sql = "SELECT * FROM empleado WHERE idEmpleado=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapEmpleado(rs);
            }

        } catch (SQLException e) {
            System.out.println("ERROR al BUSCAR EMPLEADO: " + e.getMessage());
        }
        return null;
    }
    
    public Empleado buscarPorNombre(String nombre) {
        String sql = "SELECT * FROM empleado WHERE nombres=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapEmpleado(rs);
            }

        } catch (SQLException e) {
            System.out.println("ERROR al BUSCAR EMPLEADO: " + e.getMessage());
        }
        return null;
    }

    // Login: validar idEmpleado + contraseña
    public Empleado login(String idEmpleado, String contraseña) {
        String sql = "SELECT * FROM empleado WHERE idEmpleado=? AND contraseña=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, idEmpleado);
            ps.setString(2, contraseña);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapEmpleado(rs);
            }

        } catch (SQLException e) {
            System.out.println("ERROR en LOGIN: " + e.getMessage());
        }
        return null;
    }

    // Listar todos
    public List<Empleado> obtenerEmpleados() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleado";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapEmpleado(rs));
            }

        } catch (SQLException e) {
            System.out.println("ERROR al OBTENER EMPLEADOS: " + e.getMessage());
        }

        return lista;
    }

    // Mapeo del ResultSet al objeto
    private Empleado mapEmpleado(ResultSet rs) throws SQLException {
        return new Empleado(
            rs.getString("idEmpleado"),
            rs.getString("nombres"),
            rs.getString("apellidos"),
            rs.getString("DNI"),
            rs.getString("telefono"),
            Cargo.valueOf(rs.getString("cargo")),
            rs.getFloat("salario"),
            rs.getString("contraseña")
        );
    }
}

