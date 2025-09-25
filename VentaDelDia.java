import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa las ventas de boletos de un día específico (agregación).
 * Mantiene una colección de boletos vendidos y calcula el total.
 *
 * Daniel Avendaño Ulloa
 */
public class VentaDelDia {
    /** Fecha de la venta (yyyy-MM-dd). */
    private String fechaDeLaVenta;
    /** Colección (PARTEs) de boletos vendidos (agregación TODO→PARTE). */
    private List<BoletoMuseo> boletosVendidos;

    /**
     * Crea un registro de ventas para la fecha actual.
     * Inicializa la lista de boletos vendidos.
     */
    public VentaDelDia() {
        fechaDeLaVenta = establecerFechaDeLaVenta();
        boletosVendidos = new ArrayList<>();
    }

    /**
     * Registra la venta de un boleto, agregándolo al detalle del día.
     * @param boleto boleto vendido a registrar
     */
    public void registrarVentaBoleto(BoletoMuseo boleto) {
        boletosVendidos.add(boleto);
    }

    /**
     * Calcula el monto total vendido en el día.
     * @return suma de precios de los boletos vendidos
     */
    public double calcularTotalVentaDelDia() {
        double total = 0.0;
        for (BoletoMuseo b : boletosVendidos) {
            total += b.getPrecio();
        }
        return total;
    }

    /**
     * Establece la fecha del registro en formato yyyy-MM-dd.
     * @return fecha como String
     */
    private String establecerFechaDeLaVenta() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }

    /**
     * Representación de texto del resumen de venta del día.
     * @return cadena con fecha, cantidad, detalle y total
     */
    public String toString() {
        String msg = "VentaDelDia\n";
        msg += "  Fecha: " + fechaDeLaVenta + "\n";
        msg += "  Cantidad de boletos: " + boletosVendidos.size() + "\n";
        msg += "  Detalle:\n";
        for (BoletoMuseo b : boletosVendidos) {
            msg += "    - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n";
        }
        msg += "  Total: " + calcularTotalVentaDelDia();
        return msg;
    }
}
