package Controlador;

import Modelo.Entidades.Empleado;
import Modelo.DAO.EmpleadoDAO;
import Modelo.Entidades.Cargo;
import Util.GeneradorCodigos;
import Vista.Empleados.RegistrarEmpleado;
import javax.swing.JOptionPane;

/**
 *
 * @author jesus
 */

public class RegistrarEmpleadoController {
    private RegistrarEmpleado vista = new RegistrarEmpleado();
    private EmpleadoDAO empleadoDAO;
    
    public RegistrarEmpleadoController(){
        this.empleadoDAO = new EmpleadoDAO();
        
        initController();
    }
    
    private void initController(){
        vista.botonRegistrar.addActionListener(e->registrarEmpleado());
        vista.botonVolver.addActionListener(e->volverInicioSesion());
        vista.setTitle("Registro de Usuario");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
    
    private void registrarEmpleado(){
         // 1. Obtener datos de la vista
        String nombre = vista.campoNombres.getText().trim();
        String apellidos = vista.campoApellidos.getText().trim();
        String dni = vista.campoDni.getText().trim();
        String telefono = vista.campoTelefono.getText().trim();
        String contraseña = vista.campoContraseña.getText().trim();

        // 2. Validaciones simples
        if (nombre.isEmpty() || apellidos.isEmpty() || dni.isEmpty() || contraseña.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Los campos Nombre, Apellidos, DNI y Contraseña son obligatorios.");
            return;
        }
        
        if (telefono.length() != 9) { 
            JOptionPane.showMessageDialog(vista, "El teléfono debe contener 9 dígitos.");
            return;
        }

        // 3. Crear objeto Empleado (Se genera un idEmpleado automáticamente)
        String idEmpleado = new GeneradorCodigos().generarCodigoPersona("EM", nombre, apellidos);

        Empleado empleado = new Empleado(
                idEmpleado,
                nombre,
                apellidos,
                dni,
                telefono,
                Cargo.Asistente,
                0f,
                contraseña
        );

        // 4. Guardar en la base de datos
        boolean exito = empleadoDAO.registrar(empleado);

        if (exito) {
            JOptionPane.showMessageDialog(vista, "EMPLEADO REGISTRADO con ÉXITO.");
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(vista, "ERROR al REGISTRAR el EMPLEADO. Intente nuevamente.");
        }
    }

    private void limpiarCampos() {
        vista.campoNombres.setText("");
        vista.campoApellidos.setText("");
        vista.campoDni.setText("");
        vista.campoTelefono.setText("");
        vista.campoContraseña.setText("");
    }

    
    private void volverInicioSesion(){
        LoginController login = new LoginController();
        vista.dispose();
    }  
}
