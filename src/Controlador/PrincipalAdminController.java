package Controlador;

import Vista.Principal.PrincipalAdmin;
import Modelo.Entidades.Empleado;

/**
 *
 * @author jesus
 */

public class PrincipalAdminController {
    private PrincipalAdmin vista = new PrincipalAdmin();
    private Empleado empleado;
    
    
    public PrincipalAdminController(Empleado empleado){
        this.empleado = empleado;
        
        initPrincipalController();
        
        vista.BotonClientes.addActionListener(e -> initClientes());
        vista.BotonMascotas.addActionListener(e->initMascotas());
        vista.BotonCitas.addActionListener(e->initCitas());
    }
    
    private void initPrincipalController(){
        vista.setTitle("Principal");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
        vista.TextoBienvenido.setText("¡Bienvenido, "+empleado.getNombres()+"!");
    }
    
    private void initClientes(){
        BusquedaClienteController clientesController = new BusquedaClienteController(empleado);
        vista.dispose();
    }
    
    private void initMascotas(){
        BusquedaMascotaController mascotasControlller = new BusquedaMascotaController(empleado);
        vista.dispose();
    }
    
    private void initCitas(){
        BusquedaCitasController citasController = new BusquedaCitasController(empleado);
        vista.dispose();
    }
}
