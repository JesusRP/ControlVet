package Controlador;

/**
 * 
 * @author jesus
 */

import Modelo.DAO.EmpleadoDAO;
import Modelo.Entidades.Empleado;
import Vista.LoginVista;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author jesus
 */
public class LoginController implements ActionListener {
    private LoginVista vista = new LoginVista();
    private EmpleadoDAO empleadoDAO;
    
    public LoginController(){
        this.empleadoDAO = new EmpleadoDAO();
        
        initVista();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.BotonEntrar){
            String idEmpleado = vista.CampoUsuario.getText();
            String contraseña = String.valueOf(vista.CampoContraseña.getPassword());
        
            EmpleadoDAO dao = new EmpleadoDAO();
            Empleado emp = dao.login(idEmpleado, contraseña);

            if (emp != null) {
                PrincipalAdminController principalController = new PrincipalAdminController(emp);
                vista.dispose();
            } else {
                JOptionPane.showMessageDialog(vista, "ID o contraseña incorrectos");
            }
        }
    }
    
    private void initVista(){
        this.vista.BotonEntrar.addActionListener(this);
        vista.botonRegistrarse.addActionListener(e->registrarse());
        vista.setTitle("Registro de Usuario");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
    
    private void registrarse(){
        RegistrarEmpleadoController registroEmpleado = new RegistrarEmpleadoController();
        vista.dispose();
    }
}
