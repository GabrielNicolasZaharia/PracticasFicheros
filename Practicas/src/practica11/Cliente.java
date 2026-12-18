package practica11;

import java.io.Serializable;

public class Cliente implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombreCompleto;
    private String telefono;
    private String direccion;
    private String nif;
    private boolean moroso;

    public Cliente(String nombreCompleto, String telefono, String direccion, String nif, boolean moroso) {

        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.direccion = direccion;
        this.nif = nif;
        this.moroso = moroso;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getNif() {
        return nif;
    }

    public boolean isMoroso() {
        return moroso;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombreCompleto + " | Teléfono: " + telefono + " | Dirección: " + direccion
                + " | NIF: " + nif + " | Moroso: " + (moroso ? "Sí" : "No");
    }
}
