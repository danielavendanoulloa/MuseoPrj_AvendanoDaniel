/**
 * Modela a una persona que puede tener asignado un boleto de museo.
 * Demuestra una relación de asociación con BoletoMuseo.
 *
 * Daniel Avendaño Ulloa
 */
public class Persona {
    /** Nombre completo de la persona. */
    private String nombre;
    /** Identificación (cédula u otro). */
    private String identificacion;
    /** Rol de la asociación hacia BoletoMuseo: miBoleto (navegabilidad 1). */
    private BoletoMuseo miBoleto;

    /**
     * Crea una persona con nombre e identificación.
     * @param nombre nombre de la persona
     * @param ident identificación
     */
    public Persona(String nombre, String ident) {
        this(nombre);
        identificacion = ident;
    }

    /**
     * Crea una persona con solo el nombre.
     * @param nombre nombre de la persona
     */
    public Persona(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Establece o actualiza la identificación.
     * @param pIdentificacion nueva identificación
     */
    public void setIdentificacion(String pIdentificacion) {
        identificacion = pIdentificacion;
    }

    /**
     * Asigna un boleto a la persona (asociación Persona→BoletoMuseo).
     * @param pMiBoleto referencia al boleto que se asigna
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto) {
        miBoleto = pMiBoleto;
    }

    /**
     * Consulta el número del boleto asignado a la persona.
     * @return número de boleto asignado
     * @throws NullPointerException si la persona no tiene boleto asignado
     */
    public int consultarMiNumeroDeBoleto() {
        return miBoleto.getNumeroBoleto();
    }

    /**
     * Representación de texto de la persona y su boleto (si existe).
     * @return cadena con nombre, identificación y estado del boleto
     */
    public String toString() {
        String msg = "Persona\n";
        msg += "  Nombre: " + nombre + "\n";
        msg += "  Identificacion: " + identificacion + "\n";
        if (miBoleto != null) {
            msg += "  Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n";
        } else {
            msg += "  Boleto asignado: (ninguno)\n";
        }
        return msg;
    }
}
