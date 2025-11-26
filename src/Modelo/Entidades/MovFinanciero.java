package Modelo.Entidades;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author jesus
 */

public class MovFinanciero {
    
    //Atributos
    private String idMovimiento;
    private enum medioPago{
        Efectivo, 
        Transaccion
    }
    private String descripcion;
    private float monto;
    private LocalDate fecha;
    private LocalTime hora;
    
    //Constructor
    public MovFinanciero(String idMovimiento, String descripcion, float monto, LocalDate fecha, LocalTime hora) {
        this.idMovimiento = idMovimiento;
        this.descripcion = descripcion;
        this.monto = monto;
        this.fecha = fecha;
        this.hora = hora;
    }
    
    //Métodos
    public String getIdMovimiento() {
        return idMovimiento;
    }

    public void setIdMovimiento(String idMovimiento) {
        this.idMovimiento = idMovimiento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public float getMonto() {
        return monto;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }
}
