package Modelo.Entidades;

/**
 *
 * @author jesus
 */

public class Consulta {
    
    //Atributos
    private String idConsulta;
    private String diagnostico;
    private String tratamiento;
    private String observaciones;
    private Producto[] productosUsados;
    
    //Constructor
    public Consulta(String idConsulta, String diagnostico, String tratamiento, String observaciones, Producto[] productosUsados) {
        this.idConsulta = idConsulta;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.observaciones = observaciones;
        this.productosUsados = productosUsados;
    }
    
    //Métodos
    public String getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(String idConsulta) {
        this.idConsulta = idConsulta;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Producto[] getProductosUsados() {
        return productosUsados;
    }

    public void setProductosUsados(Producto[] productosUsados) {
        this.productosUsados = productosUsados;
    }
    
    
}
