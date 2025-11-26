package Modelo.Entidades;

/**
 *
 * @author jesus
 */

public class Empleado {
    
    //Atributos
    private String idEmpleado;
    private String nombres;
    private String apellidos;
    private String dni;
    private String telefono;
    private Cargo cargo;
    private float salario;
    private String contraseña;
    
    //Constructor
    public Empleado(String idEmpleado, String nombres, String apellidos, String dni, String telefono, Cargo cargo, float salario, String contraseña) {
        this.idEmpleado = idEmpleado;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.dni = dni;
        this.telefono = telefono;
        this.cargo = cargo;
        this.salario = salario;
        this.contraseña = contraseña;
    }
    

    //Métodos
    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }
    
    public Cargo getCargo(){
        return cargo;
    }
    
    public void setCargo(Cargo cargo){
        this.cargo = cargo;
    }
    
    public String getContraseña(){
        return contraseña;
    }
    
    public void setContraseña(String contraseña){
        this.contraseña = contraseña;
    }
}
