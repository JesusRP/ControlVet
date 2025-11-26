package Controlador;

import Modelo.Entidades.Empleado;
import Modelo.DAO.MascotaDAO;
import Modelo.DAO.ClienteDAO;
import Modelo.Entidades.Mascota;
import Modelo.Entidades.Cliente;
import Modelo.Entidades.Sexo;
import Util.GeneradorCodigos;
import Vista.Mascotas.RegistrarMascota;
import javax.swing.JOptionPane;

/**
 *
 * @author jesus
 */

public class RegistrarMascotaController {
    private RegistrarMascota vista = new RegistrarMascota();
    private Empleado empleado;
    private MascotaDAO mascotaDAO;
    private ClienteDAO clienteDAO;
    
    public RegistrarMascotaController(Empleado empleado){
        this.mascotaDAO = new MascotaDAO();
        this.clienteDAO = new ClienteDAO();
        this.empleado = empleado;
        
        initController();
        
    }
    
    private void initController(){
        vista.botonRegistrar.addActionListener(e->registrarMascota());
        vista.botonVolver.addActionListener(e->volverBusquedaMascotas());
        vista.setTitle("Registrar Mascota");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
    
    private void registrarMascota(){
         // 1. Obtener datos de la vista
        String nombre = vista.campoNombre.getText().trim();
        String especie = vista.campoEspecie.getText().trim();
        String raza = vista.campoRaza.getText().trim();
        String color = vista.campoColor.getText().trim();
        String edadTxt = vista.campoEdad.getText().trim();
        String sexoSelect = (String) vista.campoSexo.getSelectedItem();
        String pesoTxt = vista.campoPeso.getText().trim();
        String nombreDueño = vista.campoNombreDueño.getText().trim();
                

        // 2. Validaciones simples
        if (nombre.isEmpty() || especie.isEmpty() || raza.isEmpty() || color.isEmpty() || nombreDueño.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Los campos Nombre, Especie, Raza, Color y Nombre del Dueño son obligatorios.");
            return;
        }
        
        //Validar edad
        int edad;
        try {
            edad = Integer.parseInt(edadTxt);
            if (edad < 0) {
                JOptionPane.showMessageDialog(vista, "La edad no puede ser negativa.");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "La edad debe ser un número entero.");
            return;
        }

        // Validar peso
        float peso;
        try {
            peso = Float.parseFloat(pesoTxt);
            if (peso < 0) {
                JOptionPane.showMessageDialog(vista, "El peso no puede ser negativo.");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "El peso debe ser un número válido.");
            return;
        }

        // Validar sexo
        Sexo sexo;
        try {
            sexo = Sexo.valueOf(sexoSelect);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Seleccione un sexo válido.");
            return;
        }
        
        //Comprobar Cliente Existente
        
        Cliente cliente = clienteDAO.buscarPorNombre(nombreDueño);

        if (cliente == null) {
            JOptionPane.showMessageDialog(vista, "No se encontró un cliente con ese nombre. Regístrelo primero.");
            return;
        }

        String idClienteReal = cliente.getIdCliente();
        

        // 3. Crear objeto mascota (Se genera un idMascota automáticamente)
        String idMascota = new GeneradorCodigos().generarCodigoMascota(nombre, especie);

        Mascota mascota = new Mascota(
                idMascota,
                nombre,
                especie,
                raza,
                color,
                edad,
                sexo,
                peso,
                idClienteReal
        );

        // 4. Guardar en la base de datos
        boolean exito = mascotaDAO.registrarMascota(mascota);

        if (exito) {
            JOptionPane.showMessageDialog(vista, "MASCOA REGISTRADA con ÉXITO.");
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(vista, "ERROR al REGISTRAR la MASCOTA. Intente nuevamente.");
        }
    }

    private void limpiarCampos() {
        vista.campoNombre.setText("");
        vista.campoEspecie.setText("");
        vista.campoRaza.setText("");
        vista.campoColor.setText("");
        vista.campoEdad.setText("");
        vista.campoPeso.setText("");
        vista.campoNombreDueño.setText("");
    }

    
    private void volverBusquedaMascotas(){
        BusquedaMascotaController busquedaMascotas = new BusquedaMascotaController(empleado);
        vista.dispose();
    }  
}
