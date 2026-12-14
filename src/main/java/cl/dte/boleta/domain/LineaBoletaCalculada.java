package cl.dte.boleta.domain;

import java.math.BigDecimal;

public record LineaBoletaCalculada(
        String descripcion,
        BigDecimal cantidad,
        BigDecimal precioUnitario,
        boolean exenta,
        BigDecimal montoLinea,
        String unidadMedida
) {
}
