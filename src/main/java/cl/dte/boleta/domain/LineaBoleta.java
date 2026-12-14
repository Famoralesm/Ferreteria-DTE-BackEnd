package cl.dte.boleta.domain;

import java.math.BigDecimal;

/**
 * Línea comercial recibida desde el sistema de ventas.
 *
 * El precio unitario se expresa en pesos chilenos y, para boletas afectas,
 * se considera IVA incluido. La cantidad admite hasta seis decimales.
 * La unidad de medida es opcional y admite hasta cuatro caracteres según SII.
 */
public record LineaBoleta(
        String descripcion,
        BigDecimal cantidad,
        BigDecimal precioUnitario,
        boolean exenta,
        String unidadMedida
) {
    /**
     * Constructor compatible con solicitudes que todavía no informan unidad.
     */
    public LineaBoleta(
            String descripcion,
            BigDecimal cantidad,
            BigDecimal precioUnitario,
            boolean exenta
    ) {
        this(descripcion, cantidad, precioUnitario, exenta, null);
    }
}
