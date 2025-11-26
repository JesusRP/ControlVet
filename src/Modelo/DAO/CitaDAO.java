package Modelo.DAO;

/**
 * 
 *@author jesus
 */

import Modelo.Conexion;
import Modelo.Entidades.Cita;
import Modelo.Entidades.CitaBusquedaDTO;
import Modelo.Entidades.EstadoCita;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {

    private Connection conn = new Conexion().conectar();

    // Insertar
    public boolean registrar(Cita cita) {
        String sql = "INSERT INTO cita (idCita, fecha, hora, motivo, estado, idMascota, idEmpleado) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cita.getIdCita());

            // fecha (LocalDate -> java.sql.Date) o NULL
            LocalDate fecha = cita.getFecha();
            if (fecha != null) {
                stmt.setDate(2, Date.valueOf(fecha));
            } else {
                stmt.setNull(2, Types.DATE);
            }

            // hora (LocalTime -> java.sql.Time) o NULL
            LocalTime hora = cita.getHora();
            if (hora != null) {
                stmt.setTime(3, Time.valueOf(hora));
            } else {
                stmt.setNull(3, Types.TIME);
            }

            stmt.setString(4, cita.getMotivo());

            // estado -> guardamos la representación string (ej: "Pendiente")
            EstadoCita estado = cita.getEstado();
            if (estado != null) {
                stmt.setString(5, estado.toString());
            } else {
                stmt.setNull(5, Types.VARCHAR);
            }

            stmt.setString(6, cita.getIdMascota());
            stmt.setString(7, cita.getIdEmpleado());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR al REGISTRAR CITA: " + e.getMessage());
            return false;
        }
    }

    // Actualizar
    public boolean actualizar(Cita cita) {
        String sql = "UPDATE cita SET fecha=?, hora=?, motivo=?, estado=?, idMascota=?, idEmpleado=? WHERE idCita=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            LocalDate fecha = cita.getFecha();
            if (fecha != null) {
                stmt.setDate(1, Date.valueOf(fecha));
            } else {
                stmt.setNull(1, Types.DATE);
            }

            LocalTime hora = cita.getHora();
            if (hora != null) {
                stmt.setTime(2, Time.valueOf(hora));
            } else {
                stmt.setNull(2, Types.TIME);
            }

            stmt.setString(3, cita.getMotivo());

            EstadoCita estado = cita.getEstado();
            if (estado != null) {
                stmt.setString(4, estado.toString());
            } else {
                stmt.setNull(4, Types.VARCHAR);
            }

            stmt.setString(5, cita.getIdMascota());
            stmt.setString(6, cita.getIdEmpleado());
            stmt.setString(7, cita.getIdCita());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR al ACTUALIZAR CITA: " + e.getMessage());
            return false;
        }
    }

    // Eliminar
    public boolean eliminar(String idCita) {
        String sql = "DELETE FROM cita WHERE idCita=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, idCita);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("ERROR al ELIMINAR CITA: " + e.getMessage());
            return false;
        }
    }

    // Buscar por ID
    public Cita buscarPorId(String idCita) {
        String sql = "SELECT * FROM cita WHERE idCita=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idCita);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {

                    Date sqlDate = rs.getDate("fecha");
                    LocalDate fecha = (sqlDate != null) ? sqlDate.toLocalDate() : null;

                    Time sqlTime = rs.getTime("hora");
                    LocalTime hora = (sqlTime != null) ? sqlTime.toLocalTime() : null;

                    String estadoStr = rs.getString("estado");
                    EstadoCita estado = EstadoCita.fromString(estadoStr);

                    return new Cita(
                        rs.getString("idCita"),
                        fecha,
                        hora,
                        rs.getString("motivo"),
                        estado,
                        rs.getString("idMascota"),
                        rs.getString("idEmpleado")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR al BUSCAR CITA: " + e.getMessage());
        }

        return null;
    }

    public List<CitaBusquedaDTO> buscarPorFecha(LocalDate fecha) {
        List<CitaBusquedaDTO> lista = new ArrayList<>();

        String sql = """
            SELECT c.fecha,
                   c.estado,
                   m.nombre AS nombreMascota,
                   m.especie,
                   e.nombres AS nombreEmpleado
            FROM cita c
            INNER JOIN mascota m ON c.idMascota = m.idMascota
            INNER JOIN empleado e ON c.idEmpleado = e.idEmpleado
            WHERE c.fecha = ?
        """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(fecha));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {

                    CitaBusquedaDTO dto = new CitaBusquedaDTO();

                    dto.setFecha(rs.getDate("fecha").toLocalDate());
                    dto.setEstado(EstadoCita.fromString(rs.getString("estado")));
                    dto.setNombreMascota(rs.getString("nombreMascota"));
                    dto.setEspecie(rs.getString("especie"));
                    dto.setNombreEmpleado(rs.getString("nombreEmpleado"));

                    lista.add(dto);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    // Listar todos
    public List<Cita> obtenerCitas() {
        List<Cita> lista = new ArrayList<>();
        String sql = "SELECT * FROM cita";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Date sqlDate = rs.getDate("fecha");
                LocalDate fecha = (sqlDate != null) ? sqlDate.toLocalDate() : null;

                Time sqlTime = rs.getTime("hora");
                LocalTime hora = (sqlTime != null) ? sqlTime.toLocalTime() : null;

                String estadoStr = rs.getString("estado");
                EstadoCita estado = EstadoCita.fromString(estadoStr);

                Cita c = new Cita(
                    rs.getString("idCita"),
                    fecha,
                    hora,
                    rs.getString("motivo"),
                    estado,
                    rs.getString("idMascota"),
                    rs.getString("idEmpleado")
                );

                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println("ERROR al OBTENER CITAS: " + e.getMessage());
        }

        return lista;
    }
    
    public List<CitaBusquedaDTO> obtenerParaTabla() {
        List<CitaBusquedaDTO> lista = new ArrayList<>();

        String sql = """
            SELECT c.fecha,
                   c.estado,
                   m.nombre AS nombreMascota,
                   m.especie AS especieMascota,
                   e.nombres AS nombreEmpleado
            FROM cita c
            INNER JOIN mascota m ON c.idMascota = m.idMascota
            INNER JOIN empleado e ON c.idEmpleado = e.idEmpleado
            ORDER BY c.fecha ASC, c.hora ASC
        """;

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                CitaBusquedaDTO dto = new CitaBusquedaDTO();

                dto.setFecha(rs.getDate("fecha").toLocalDate());
                dto.setEstado(EstadoCita.fromString(rs.getString("estado")));
                dto.setNombreMascota(rs.getString("nombreMascota"));
                dto.setEspecie(rs.getString("especieMascota"));
                dto.setNombreEmpleado(rs.getString("nombreEmpleado"));

                lista.add(dto);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
