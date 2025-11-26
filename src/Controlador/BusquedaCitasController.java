package Controlador;

import Modelo.DAO.CitaDAO;
import Modelo.Entidades.CitaBusquedaDTO;
import Modelo.Entidades.Empleado;
import Vista.Citas.BusquedaCitas;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author jesus
 */

public class BusquedaCitasController implements ActionListener {
    private BusquedaCitas vista = new BusquedaCitas();
    private CitaDAO citaDAO;
    private Empleado empleado;
    
    public BusquedaCitasController(Empleado empleado){
        this.citaDAO = new CitaDAO();
        this.empleado = empleado;
        
        this.vista.BotonBuscarCita.addActionListener(this);
        this.vista.botonVolver.addActionListener(this);
        this.vista.botonRegistrarCita.addActionListener(this);
        
        initController();
        cargarTodasLasCitas();
    }
    
    private void initController(){
        vista.setTitle("Citas");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.BotonBuscarCita) {
            buscarCitas();
        }
        if (e.getSource() == vista.botonVolver) {
            volverPrincipal();
        }
        if (e.getSource() == vista.botonRegistrarCita) {
            registroCita();
        }
    }
    
    private void buscarCitas() {
        try {
            String fechaTexto = vista.CampoFecha.getText().trim();
            if (fechaTexto.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Ingrese una fecha.");
                return;
            }

            LocalDate fecha = LocalDate.parse(fechaTexto);

            // Consultar citas
            List<CitaBusquedaDTO> citas = citaDAO.buscarPorFecha(fecha);

            // Llenar tabla
            llenarTabla(citas);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Fecha inválida. Formato requerido: AAAA-MM-DD");
        }
    }
    
    private void cargarTodasLasCitas() {
        List<CitaBusquedaDTO> citas = citaDAO.obtenerParaTabla();
        llenarTabla(citas);
    }
    
    private void volverPrincipal(){
        PrincipalAdminController principal = new PrincipalAdminController(empleado);
        vista.dispose();
    }
    
    private void registroCita(){
        RegistrarCitaController registoCita = new RegistrarCitaController(empleado);
        vista.dispose();
    }
    
    private void llenarTabla(List<CitaBusquedaDTO> citas) {
        DefaultTableModel modelo = (DefaultTableModel) vista.TablaCitas.getModel();
        modelo.setRowCount(0);

        for (CitaBusquedaDTO c : citas) {
            modelo.addRow(new Object[]{
                c.getFecha(),
                c.getEstado().toString(),
                c.getNombreMascota(),
                c.getEspecie(),
                c.getNombreEmpleado()
            });
        }
    }
}
