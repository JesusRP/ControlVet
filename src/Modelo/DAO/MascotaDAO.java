package Modelo.DAO;

/**
 * 
 * @author jesus
 */

import Modelo.Conexion;
import Modelo.Entidades.Mascota;
import Modelo.Entidades.Sexo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {

    private Connection conn = new Conexion().conectar();

    // -------------------------------------------
    // Convertir de ResultSet → Objeto Mascota
    // -------------------------------------------
    private Mascota mapearMascota(ResultSet rs) throws SQLException {
        Mascota m = new Mascota();

        m.setIdMascota(rs.getString("idMascota"));
        m.setNombre(rs.getString("nombre"));
        m.setEspecie(rs.getString("especie"));
        m.setRaza(rs.getString("raza"));
        m.setColor(rs.getString("color"));
        m.setEdad(rs.getInt("edad"));

        // Convertir cadenas a ENUM
        String sexoStr = rs.getString("sexo");
        m.setSexo(Sexo.valueOf(sexoStr)); 

        m.setPeso(rs.getFloat("peso"));
        m.setIdCliente(rs.getString("idCliente"));

        return m;
    }

    // -------------------------------------------
    // Crear mascota
    // -------------------------------------------
    public boolean registrarMascota(Mascota m) {
        String sql = "INSERT INTO mascota VALUES (?,?,?,?,?,?,?,?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getIdMascota());
            ps.setString(2, m.getNombre());
            ps.setString(3, m.getEspecie());
            ps.setString(4, m.getRaza());
            ps.setString(5, m.getColor());
            ps.setInt(6, m.getEdad());
            ps.setString(7, m.getSexo().name()); // ENUM → String
            ps.setFloat(8, m.getPeso());
            ps.setString(9, m.getIdCliente());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // -------------------------------------------
    // Buscar mascota por ID
    // -------------------------------------------
    public Mascota buscarPorId(String id) {
        String sql = "SELECT * FROM mascota WHERE idMascota = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapearMascota(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    
    public Mascota buscarPorNombre(String nombre) {
        String sql = "SELECT * FROM mascota WHERE nombre = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapearMascota(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // -------------------------------------------
    // Listar todas las mascotas
    // -------------------------------------------
    public List<Mascota> obtenerMascotas() {
        List<Mascota> lista = new ArrayList<>();
        String sql = "SELECT * FROM mascota";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearMascota(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // -------------------------------------------
    // Actualizar mascota
    // -------------------------------------------
    public boolean actualizarMascota(Mascota m) {
        String sql = """
                UPDATE mascota SET
                    nombre=?, especie=?, raza=?, color=?, edad=?, sexo=?, peso=?, idCliente=?
                WHERE idMascota=?
                """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getNombre());
            ps.setString(2, m.getEspecie());
            ps.setString(3, m.getRaza());
            ps.setString(4, m.getColor());
            ps.setInt(5, m.getEdad());
            ps.setString(6, m.getSexo().name());
            ps.setFloat(7, m.getPeso());
            ps.setString(8, m.getIdCliente());
            ps.setString(9, m.getIdMascota());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // -------------------------------------------
    // Eliminar mascota por ID
    // -------------------------------------------
    public boolean eliminarMascota(String id) {
        String sql = "DELETE FROM mascota WHERE idMascota = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
