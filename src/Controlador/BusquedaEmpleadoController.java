package Controlador;

/**
 * 
 * @author jesus
 */

import Vista.Clientes.BusquedaClientes;
import Modelo.DAO.ClienteDAO;
import Modelo.Entidades.Cliente;
import Modelo.Entidades.Empleado;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class BusquedaEmpleadoController{

    private BusquedaClientes vista = new BusquedaClientes();
    private ClienteDAO clienteDAO;
    private Empleado empleado;

    public BusquedaEmpleadoController(Empleado emp) {
        this.clienteDAO = new ClienteDAO();
        this.empleado = emp;

        initController();
        
        cargarTablaCompleta();
    }

    private void initController() {
        vista.BotonBuscarCliente.addActionListener(e -> buscarCliente());
        vista.botonRegistrarCliente.addActionListener(e-> ventanaRegistroCliente());
        vista.botonVolver.addActionListener(e -> volverPrincipal());
        vista.setTitle("Clientes");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
        cargarTablaCompleta();
    }

    private void buscarCliente() {
        String texto = vista.CampoNombreCliente.getText().trim();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingrese un dato para buscar.");
            return;
        }

        Cliente resultado = clienteDAO.buscarPorNombre(texto);
        
        if (resultado == null){
            JOptionPane.showMessageDialog(vista, "Cliente no registrado");
        }
        else{
            mostrarResultado(resultado);
        }
    }

    private void cargarTablaCompleta() {
        List<Cliente> lista = clienteDAO.obtenerClientes();
        llenarTabla(lista);
    }

    private void llenarTabla(List<Cliente> clientes) {
        DefaultTableModel model = (DefaultTableModel) vista.TablaClientes.getModel();
        model.setRowCount(0);

        for (Cliente c : clientes) {
            model.addRow(new Object[]{
                    c.getNombres(),
                    c.getApellidos(),
            });
        }
    }
    
    private void mostrarResultado(Cliente result) {
        DefaultTableModel model = (DefaultTableModel) vista.TablaClientes.getModel();
        model.setRowCount(0);

        model.addRow(new Object[]{
            result.getNombres(),
            result.getApellidos(),
        });
    }
    
    private void volverPrincipal(){
        PrincipalAdminController vistaPrincipal = new PrincipalAdminController(empleado);
        vista.dispose();
    }
    
    private void ventanaRegistroCliente(){
        RegistrarClienteController registroClientes = new RegistrarClienteController(empleado);
        vista.dispose();
    }
}

