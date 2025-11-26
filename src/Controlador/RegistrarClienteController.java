package Controlador;

import Modelo.Entidades.Empleado;
import Modelo.DAO.ClienteDAO;
import Modelo.Entidades.Cliente;
import Util.GeneradorCodigos;
import Vista.Clientes.RegistrarCliente;
import javax.swing.JOptionPane;

/**
 *
 * @author jesus
 */

public class RegistrarClienteController {
    private RegistrarCliente vista = new RegistrarCliente();
    private Empleado empleado;
    private ClienteDAO clienteDAO;
    
    public RegistrarClienteController(Empleado empleado){
        this.clienteDAO = new ClienteDAO();
        this.empleado = empleado;
        
        initController();
        
    }
    
    private void initController(){
        vista.botonRegistrar.addActionListener(e->registrarCliente());
        vista.botonVolver.addActionListener(e->volverBusquedaClientes());
        vista.setTitle("Registrar Cliente");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
    
    private void registrarCliente(){
         // 1. Obtener datos de la vista
        String nombre = vista.campoNombres.getText().trim();
        String apellidos = vista.campoApellidos.getText().trim();
        String dni = vista.campoDni.getText().trim();
        String telefono = vista.campoTelefono.getText().trim();
        String correo = vista.campoCorreo.getText().trim();

        // 2. Validaciones simples
        if (nombre.isEmpty() || apellidos.isEmpty() || dni.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Los campos Nombre, Apellidos y DNI son obligatorios.");
            return;
        }
        
        if (telefono.length() != 9) { 
            JOptionPane.showMessageDialog(vista, "El teléfono debe contener 9 dígitos.");
            return;
        }

        if (!correo.contains("@") || !correo.contains(".")) {
            JOptionPane.showMessageDialog(vista,"Ingrese un correo válido.");
            return;
        }

        // 3. Crear objeto Cliente (Se genera un idCliente automáticamente)
        String idCliente = new GeneradorCodigos().generarCodigoPersona("CL", nombre, apellidos);

        Cliente cliente = new Cliente(
                idCliente,
                nombre,
                apellidos,
                dni,
                telefono,
                correo
        );

        // 4. Guardar en la base de datos
        boolean exito = clienteDAO.insertar(cliente);

        if (exito) {
            JOptionPane.showMessageDialog(vista, "CLIENTE REGISTRADO con ÉXITO.");
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(vista, "ERROR al REGISTRAR el CLIENTE. Intente nuevamente.");
        }
    }

    private void limpiarCampos() {
        vista.campoNombres.setText("");
        vista.campoApellidos.setText("");
        vista.campoDni.setText("");
        vista.campoTelefono.setText("");
        vista.campoCorreo.setText("");
    }

    
    private void volverBusquedaClientes(){
        BusquedaClienteController busquedaClientes = new BusquedaClienteController(empleado);
        vista.dispose();
    }  
}
