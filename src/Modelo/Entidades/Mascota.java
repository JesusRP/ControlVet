package Modelo.Entidades;

/**
 *
 * @author jesus
 */

public class Mascota {
    
    //Atributos
    private String idMascota;
    private String nombre;
    private String especie;
    private String raza;
    private String color;
    private int edad;
    private Sexo sexo;
    private float peso;
    private String idCliente;
    
    //Constructor
    public Mascota(String idMascota, String nombre, String especie, String raza, String color, int edad, Sexo sexo, float peso, String idCliente) {
        this.idMascota = idMascota;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.color = color;
        this.edad = edad;
        this.sexo = sexo;
        this.peso = peso;
        this.idCliente = idCliente;
    }
    
    public Mascota(){
    }
    
    //Métodos
    public String getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(String idMascota) {
        this.idMascota = idMascota;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }
    
}
