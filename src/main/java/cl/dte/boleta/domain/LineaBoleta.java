package cl.dte.boleta.domain;

import java.math.BigDecimal;

/**
 * Línea comercial recibida desde el sistema de ventas.
 *
 * El precio unitario se expresa en pesos chilenos y, para boletas afectas,
 * se considera IVA incluido. La cantidad admite hasta seis decimales.
 */
public record LineaBoleta(
        String descripcion,
        BigDecimal cantidad,
        BigDecimal precioUnitario,
        boolean exenta
) {
}
