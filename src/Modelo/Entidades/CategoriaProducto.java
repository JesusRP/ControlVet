package Modelo.Entidades;

/**
 * 
 * @author jesus
 */

public enum CategoriaProducto {
    MEDICAMENTO_VETERINARIO("Medicamento_Veterinario"),
    MATERIAL_MEDICO("Material_Medico"),
    LIMPIEZA("Limpieza");

    private final String dbValue;

    CategoriaProducto(String dbValue) {
        this.dbValue = dbValue;
    }

    @Override
    public String toString() {
        return dbValue;
    }

    public static CategoriaProducto fromString(String value) {
        if (value == null) return null;

        switch (value) {
            case "Medicamento_Veterinario": return MEDICAMENTO_VETERINARIO;
            case "Material_Medico": return MATERIAL_MEDICO;
            case "Limpieza": return LIMPIEZA;
            default: throw new IllegalArgumentException("Categoría desconocida: " + value);
        }
    }
}

