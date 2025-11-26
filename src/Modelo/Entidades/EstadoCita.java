package Modelo.Entidades;

/**
 * 
 * @author jesus
 */

public enum EstadoCita {
    Pendiente("Pendiente"),
    Cancelada("Cancelada"),
    Atendida("Atendida");

    private final String dbValue;

    EstadoCita(String dbValue) {
        this.dbValue = dbValue;
    }

    @Override
    public String toString() {
        return dbValue;
    }

    public static EstadoCita fromString(String value) {
        if (value == null) return null;
        switch (value) {
            case "Pendiente": return Pendiente;
            case "Cancelada": return Cancelada;
            case "Atendida":  return Atendida;
            default: throw new IllegalArgumentException("Estado desconocido: " + value);
        }
    }
}
