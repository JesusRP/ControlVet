package Util;

/**
 *
 * @author jesus
 */

public class GeneradorCodigos {
    //Prefijo 2 caracteres - nombres 3 caracteres - apellidos 3 caracteres - numero 2 caracteres
    public String generarCodigoPersona(String prefijo, String nombres, String apellidos){
        String nombreMayus = nombres.toUpperCase();
        String apellidosMayus = apellidos.toUpperCase();
        return prefijo + "-" + nombreMayus.substring(0, 2) + apellidosMayus.substring(0, 3) + Integer.toString(aleatorio());
    }
    public String generarCodigoMascota(String nombres, String especie){
        String prefijo = "MA";
        String nombreMayus = nombres.toUpperCase();
        String especieMayus = especie.toUpperCase();
        return prefijo + "-" + nombreMayus.substring(0, 2) + especieMayus.substring(0, 3) + Integer.toString(aleatorio());
    }
    
    public String generarCodigoCita(String nombreMascota, String nombreEmpleado){
        String prefijo = "CI";
        String mascotaMayus = nombreMascota.toUpperCase();
        String empleadoMayus = nombreEmpleado.toUpperCase();
        return prefijo + "-" + mascotaMayus.substring(0, 2) + empleadoMayus.substring(0, 2) + Integer.toString(aleatorio());
    }
    
    public String generarCodigoConsulta(String nombreMascota, String nombreEmpleado){
        String prefijo = "CO";
        String mascotaMayus = nombreMascota.toUpperCase();
        String empleadoMayus = nombreEmpleado.toUpperCase();
        return prefijo + "-" + mascotaMayus.substring(0, 2) + empleadoMayus.substring(0, 2) + Integer.toString(aleatorio());
    }
    
    public String generarCodigoFinanciero(){
        String prefijo = "MF";
        return prefijo + "-" + Integer.toString(aleatorio());
    }
    
    public String generarCodigoProducto(String nombreProducto){
        String prefijo = "PR";
        String productoMayus = nombreProducto.toUpperCase();
        return prefijo + "-" + productoMayus.substring(0, 4) + Integer.toString(aleatorio());
    }
    
    public Integer aleatorio(){
        int min = 1;
        int max = 99;
        Integer enteroAleatorio = (int)(Math.random()*(max - min + 1)) + min;
        return enteroAleatorio;
    }
}
