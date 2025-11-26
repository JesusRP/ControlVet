package Modelo.DAO;

import Modelo.Conexion;
import Modelo.Entidades.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    
    private Connection conn = new Conexion().conectar();

    // INSERTAR
    public boolean insertar(Cliente c) {
        String sql = "INSERT INTO cliente (idCliente, nombre, apellidos, DNI, telefono, correo) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getIdCliente());
            stmt.setString(2, c.getNombres());
            stmt.setString(3, c.getApellidos());
            stmt.setString(4, c.getDni());
            stmt.setString(5, c.getTelefono());
            stmt.setString(6, c.getCorreo());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR al REGISTRAR CLIENTE: " + e.getMessage());
            return false;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(Cliente c) {
        String sql = "UPDATE cliente SET nombre=?, apellidos=?, DNI=?, telefono=?, correo=? "
                   + "WHERE idCliente=?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getNombres());
            stmt.setString(2, c.getApellidos());
            stmt.setString(3, c.getDni());
            stmt.setString(4, c.getTelefono());
            stmt.setString(5, c.getCorreo());
            stmt.setString(6, c.getIdCliente());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR al ACTUALIZAR CLIENTE: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(String idCliente) {
        String sql = "DELETE FROM cliente WHERE idCliente=?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, idCliente);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR al ELIMINAR CLIENTE: " + e.getMessage());
            return false;
        }
    }

    // BUSCAR POR ID
    public Cliente buscarPorId(String idCliente) {
        String sql = "SELECT * FROM cliente WHERE idCliente=?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idCliente);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                        rs.getString("idCliente"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("DNI"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR al BUSCAR CLIENTE: " + e.getMessage());
        }

        return null;
    }
    
    // BUSCAR POR NOMBRE
    public Cliente buscarPorNombre(String nombre) {
        String sql = "SELECT * FROM cliente WHERE nombre=?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                        rs.getString("idCliente"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("DNI"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR al BUSCAR CLIENTE: " + e.getMessage());
        }

        return null;
    }

    // LISTAR TODOS
    public List<Cliente> obtenerClientes() {
        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM cliente";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Cliente c = new Cliente(
                    rs.getString("idCliente"),
                    rs.getString("nombre"),
                    rs.getString("apellidos"),
                    rs.getString("DNI"),
                    rs.getString("telefono"),
                    rs.getString("correo")
                );

                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println("ERROR al OBTENER CLIENTES: " + e.getMessage());
        }

        return lista;
    }
}
