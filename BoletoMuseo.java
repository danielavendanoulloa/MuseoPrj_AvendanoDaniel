import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Representa un boleto de museo con número único, precio y fecha de emisión.
 * Implementa un contador estático para asignar números consecutivos.
 *
 * Daniel Avendaño Ulloa
 */
public class BoletoMuseo {
    /** Precio del boleto. */
    private double precio;
    /** Número único del boleto (consecutivo global). */
    private int numeroBoleto;
    /** Fecha de emisión en formato yyyy-MM-dd. */
    private String fechaEmision;
    /** Contador global de boletos creados. */
    private static int contador = 0;

    /**
     * Crea un boleto con el precio indicado, asignando número consecutivo
     * y estableciendo la fecha de emisión actual.
     *
     * @param precio costo del boleto
     */
    public BoletoMuseo(double precio) {
        this.precio = precio;
        contador++;
        this.numeroBoleto = contador;
        this.fechaEmision = establecerFechaEmisionBoleto();
    }

    /**
     * Establece la fecha de emisión con la fecha actual en formato yyyy-MM-dd.
     * @return fecha formateada como String
     */
    private String establecerFechaEmisionBoleto() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }

    /**
     * Obtiene el contador global de boletos creados.
     * @return valor del contador estático
     */
    public static int getContador() {
        return contador;
    }

    /**
     * Obtiene el número único del boleto.
     * @return número de boleto
     */
    public int getNumeroBoleto() {
        return numeroBoleto;
    }

    /**
     * Obtiene el precio del boleto.
     * @return precio
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Representación de texto del boleto.
     * @return cadena con número, precio y fecha de emisión
     */
    public String toString() {
        String msg = "BoletoMuseo\n";
        msg += "  Numero: " + numeroBoleto + "\n";
        msg += "  Precio: " + precio + "\n";
        msg += "  Fecha Emision: " + fechaEmision;
        return msg;
    }
}
