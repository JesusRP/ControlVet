package Modelo.DAO;

/**
 * 
 *@author jesus
 */

import Modelo.Entidades.Producto;
import Modelo.Entidades.CategoriaProducto;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    private Connection conn;

    public ProductoDAO(Connection conn) {
        this.conn = conn;
    }

    // INSERTAR
    public boolean insertar(Producto p) {
        String sql = "INSERT INTO producto (idProducto, nombre, descripcion, categoria, precioCompra, precioVenta, stock, stockMin, fechaVencimiento, proveedor) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getIdProducto());
            stmt.setString(2, p.getNombre());
            stmt.setString(3, p.getDescripcion());

            // Enum
            if (p.getCategoria() != null) {
                stmt.setString(4, p.getCategoria().toString());
            } else {
                stmt.setNull(4, Types.VARCHAR);
            }

            stmt.setFloat(5, p.getPrecioCompra());
            stmt.setFloat(6, p.getPrecioVenta());
            stmt.setInt(7, p.getStock());
            stmt.setInt(8, p.getMinStock());

            // fecha (LocalDate -> java.sql.Date)
            if (p.getFechaVencimiento() != null) {
                stmt.setDate(9, Date.valueOf(p.getFechaVencimiento()));
            } else {
                stmt.setNull(9, Types.DATE);
            }

            stmt.setString(10, p.getProveedor());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR al REGISTRAR PRODUCTO: " + e.getMessage());
            return false;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(Producto p) {
        String sql = "UPDATE producto SET nombre=?, descripcion=?, categoria=?, precioCompra=?, precioVenta=?, "
                + "stock=?, stockMin=?, fechaVencimiento=?, proveedor=? WHERE idProducto=?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNombre());
            stmt.setString(2, p.getDescripcion());

            if (p.getCategoria() != null) {
                stmt.setString(3, p.getCategoria().toString());
            } else {
                stmt.setNull(3, Types.VARCHAR);
            }

            stmt.setFloat(4, p.getPrecioCompra());
            stmt.setFloat(5, p.getPrecioVenta());
            stmt.setInt(6, p.getStock());
            stmt.setInt(7, p.getMinStock());

            if (p.getFechaVencimiento() != null) {
                stmt.setDate(8, Date.valueOf(p.getFechaVencimiento()));
            } else {
                stmt.setNull(8, Types.DATE);
            }

            stmt.setString(9, p.getProveedor());
            stmt.setString(10, p.getIdProducto());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR al ACTUALIZAR PRODUCTO: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(String idProducto) {
        String sql = "DELETE FROM producto WHERE idProducto=?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, idProducto);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("ERROR al ELIMINAR PRODUCTO: " + e.getMessage());
            return false;
        }
    }

    // BUSCAR POR ID
    public Producto buscarPorId(String idProducto) {
        String sql = "SELECT * FROM producto WHERE idProducto=?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idProducto);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {

                    Date sqlDate = rs.getDate("fechaVencimiento");
                    LocalDate fecha = (sqlDate != null) ? sqlDate.toLocalDate() : null;

                    CategoriaProducto categoria = CategoriaProducto.fromString(rs.getString("categoria"));

                    return new Producto(
                            rs.getString("idProducto"),
                            rs.getString("nombre"),
                            rs.getString("descripcion"),
                            categoria,
                            rs.getFloat("precioCompra"),
                            rs.getFloat("precioVenta"),
                            rs.getInt("stock"),
                            rs.getInt("stockMin"),
                            fecha,
                            rs.getString("proveedor")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR al BUSCAR PRODUCTO: " + e.getMessage());
        }

        return null;
    }

    // LISTAR TODOS
    public List<Producto> obtenerProductos() {
        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM producto";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Date sqlDate = rs.getDate("fechaVencimiento");
                LocalDate fecha = (sqlDate != null) ? sqlDate.toLocalDate() : null;

                CategoriaProducto categoria = CategoriaProducto.fromString(rs.getString("categoria"));

                Producto p = new Producto(
                        rs.getString("idProducto"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        categoria,
                        rs.getFloat("precioCompra"),
                        rs.getFloat("precioVenta"),
                        rs.getInt("stock"),
                        rs.getInt("stockMin"),
                        fecha,
                        rs.getString("proveedor")
                );

                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("ERROR al OBTENER PRODUCTOS: " + e.getMessage());
        }

        return lista;
    }
}
