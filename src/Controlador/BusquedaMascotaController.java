package Controlador;

/**
 * 
 * @author jesus
 */

import Vista.Mascotas.BusquedaMascotas;
import Modelo.DAO.MascotaDAO;
import Modelo.DAO.ClienteDAO;
import Modelo.Entidades.Cliente;
import Modelo.Entidades.Mascota;
import Modelo.Entidades.Empleado;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class BusquedaMascotaController{

    private BusquedaMascotas vista = new BusquedaMascotas();
    private MascotaDAO mascotaDAO;
    private ClienteDAO clienteDAO;
    private Empleado empleado;

    public BusquedaMascotaController(Empleado emp) {
        this.mascotaDAO = new MascotaDAO();
        this.clienteDAO = new ClienteDAO();
        this.empleado = emp;

        initController();
        
        cargarTablaCompleta();
    }

    private void initController() {
        vista.BotonBuscarMascota.addActionListener(e -> buscarMascota());
        vista.botonRegistrarMascota.addActionListener(e-> ventanaRegistroMascota());
        vista.botonVolver.addActionListener(e -> volverPrincipal());
        vista.setTitle("Mascotas");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
        cargarTablaCompleta();
    }

    private void buscarMascota() {
        String texto = vista.campoNombreMascota.getText().trim();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingrese un dato para buscar.");
            return;
        }

        Mascota resultado = mascotaDAO.buscarPorNombre(texto);
        
        if (resultado == null){
            JOptionPane.showMessageDialog(vista, "Mascota no registrada");
        }
        else{
            mostrarResultado(resultado);
        }
    }

    private void cargarTablaCompleta() {
        List<Mascota> lista = mascotaDAO.obtenerMascotas();
        llenarTabla(lista);
    }

    private void llenarTabla(List<Mascota> mascotas) {
        DefaultTableModel model = (DefaultTableModel) vista.TablaMascotas.getModel();
        model.setRowCount(0);

        for (Mascota m : mascotas) {
            String idDueño = m.getIdCliente();
            Cliente cliente = clienteDAO.buscarPorId(idDueño);
            String dueño = cliente.getNombres() + " " + cliente.getApellidos();
            model.addRow(new Object[]{
                    m.getNombre(),
                    dueño,
                    m.getRaza()
            });
        }
    }
    
    private void mostrarResultado(Mascota result) {
        DefaultTableModel model = (DefaultTableModel) vista.TablaMascotas.getModel();
        model.setRowCount(0);
        String idDueño = result.getIdCliente();
        Cliente cliente = clienteDAO.buscarPorId(idDueño);
        String dueño = cliente.getNombres() + " " + cliente.getApellidos();
        model.addRow(new Object[]{
            result.getNombre(),
            dueño,
            result.getRaza(),
        });
    }
    
    private void volverPrincipal(){
        PrincipalAdminController vistaPrincipal = new PrincipalAdminController(empleado);
        vista.dispose();
    }
    
    private void ventanaRegistroMascota(){
        RegistrarMascotaController registroMascotas = new RegistrarMascotaController(empleado);
        vista.dispose();
    }
}

