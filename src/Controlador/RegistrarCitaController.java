package Controlador;

import Modelo.DAO.CitaDAO;
import Modelo.DAO.MascotaDAO;
import Modelo.DAO.EmpleadoDAO;
import Modelo.Entidades.Cita;
import Modelo.Entidades.EstadoCita;
import Modelo.Entidades.Mascota;
import Modelo.Entidades.Empleado;
import Util.GeneradorCodigos;
import Vista.Citas.RegistrarCita;

import javax.swing.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class RegistrarCitaController {

    private RegistrarCita vista = new RegistrarCita();
    private CitaDAO citaDAO;
    private MascotaDAO mascotaDAO;
    private EmpleadoDAO empleadoDAO;
    private Empleado empleado;

    public RegistrarCitaController(Empleado empleado) {
        this.citaDAO = new CitaDAO();
        this.mascotaDAO = new MascotaDAO();
        this.empleadoDAO = new EmpleadoDAO();
        this.empleado = empleado;

        initController();
    }

    private void initController() {
        vista.botonRegistrar.addActionListener(e -> registrarCita());
        vista.botonVolver.addActionListener(e -> volverBusqueda());
        vista.setTitle("Registrar Cita");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    private void registrarCita() {

        try {
            // Obtener datos de la vista
            String fechaTxt = vista.campoFecha.getText().trim();
            String horaTxt = vista.campoHora.getText().trim();
            String motivo = vista.campoMotivo.getText().trim();
            String nombreMascota = vista.campoMascota.getText().trim();
            String nombreEmpleado = vista.campoEmpleado.getText().trim();

            // Validaciones básicas
            if (fechaTxt.isEmpty() || horaTxt.isEmpty() || nombreMascota.isEmpty() || nombreEmpleado.isEmpty()) {

                JOptionPane.showMessageDialog(vista, "Debe completar Fecha, Hora, Mascota y Empleado.");
                return;
            }

            LocalDate fecha = LocalDate.parse(fechaTxt);
            LocalTime hora = LocalTime.parse(horaTxt);

            // Buscar Mascota por nombre
            Mascota mascota = mascotaDAO.buscarPorNombre(nombreMascota);
            if (mascota == null) {
                JOptionPane.showMessageDialog(vista, "No existe una mascota registrada con ese nombre.");
                return;
            }

            // Buscar Empleado por nombre
            Empleado empleado = empleadoDAO.buscarPorNombre(nombreEmpleado);
            if (empleado == null) {
                JOptionPane.showMessageDialog(vista, "No existe un empleado registrado con ese nombre.");
                return;
            }

            // Construir la cita
            String idCita = new GeneradorCodigos().generarCodigoCita(nombreMascota, nombreEmpleado);

            Cita cita = new Cita(
                    idCita,
                    fecha,
                    hora,
                    motivo.isEmpty() ? null : motivo,
                    EstadoCita.Pendiente,    // por defecto al registrar
                    mascota.getIdMascota(),
                    empleado.getIdEmpleado()
            );

            // Insertar en la BD
            boolean exito = citaDAO.registrar(cita);

            if (exito) {
                JOptionPane.showMessageDialog(vista,
                        "Cita registrada correctamente.");
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(vista,
                        "Error al registrar la cita.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista,"Error: Verifique el formato de la fecha y hora.\n" + "Fecha: YYYY-MM-DD\nHora: HH:MM");
        }
    }

    private void limpiarCampos() {
        vista.campoFecha.setText("");
        vista.campoHora.setText("");
        vista.campoMotivo.setText("");
        vista.campoMascota.setText("");
        vista.campoEmpleado.setText("");
    }
    
    private void volverBusqueda(){
        BusquedaCitasController busquedaCitas = new BusquedaCitasController(empleado);
        vista.dispose();
    }
}
