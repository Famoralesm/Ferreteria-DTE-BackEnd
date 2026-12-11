package cl.dte.boleta.domain;

import java.math.BigDecimal;
import java.util.List;

public record ResultadoCalculoBoleta(
        TipoDocumentoBoleta tipoDocumento,
        BigDecimal tasaIva,
        BigDecimal montoNeto,
        BigDecimal montoIva,
        BigDecimal montoExento,
        BigDecimal montoTotal,
        List<LineaBoletaCalculada> lineas
) {
    public ResultadoCalculoBoleta {
        lineas = List.copyOf(lineas);
    }
}
