package cl.dte.boleta.application;

import cl.dte.boleta.domain.LineaBoleta;
import cl.dte.boleta.domain.LineaBoletaCalculada;
import cl.dte.boleta.domain.ResultadoCalculoBoleta;
import cl.dte.boleta.domain.TipoDocumentoBoleta;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Calcula los totales tributarios de boletas 39 y 41.
 *
 * En boletas afectas los precios se reciben con IVA incluido. El cálculo
 * se realiza sobre los totales de las líneas afectas, de acuerdo con el
 * formato de boletas del SII cuando no se informa IndMntNeto.
 */
@Service
public class CalculadoraBoleta {

    private static final BigDecimal TASA_IVA = new BigDecimal("0.19");
    private static final BigDecimal FACTOR_IVA_INCLUIDO = BigDecimal.ONE.add(TASA_IVA);
    private static final BigDecimal CERO = BigDecimal.ZERO.setScale(0);
    private static final int ESCALA_CANTIDAD_MAXIMA = 6;
    private static final int MAXIMO_LINEAS = 1_000;
    private static final int LARGO_MAXIMO_DESCRIPCION = 80;
    private static final int LARGO_MAXIMO_UNIDAD_MEDIDA = 4;

    public ResultadoCalculoBoleta calcular(
            TipoDocumentoBoleta tipoDocumento,
            List<LineaBoleta> lineas
    ) {
        validarSolicitud(tipoDocumento, lineas);

        BigDecimal montoAfectoBruto = CERO;
        BigDecimal montoExento = CERO;
        List<LineaBoletaCalculada> lineasCalculadas = new ArrayList<>(lineas.size());

        for (LineaBoleta linea : lineas) {
            validarLinea(tipoDocumento, linea);

            BigDecimal montoLinea = linea.cantidad()
                    .multiply(linea.precioUnitario())
                    .setScale(0, RoundingMode.HALF_UP);

            if (montoLinea.signum() <= 0) {
                throw new SolicitudBoletaInvalidaException(
                        "El monto calculado de cada línea debe ser mayor a cero."
                );
            }

            if (linea.exenta()) {
                montoExento = montoExento.add(montoLinea);
            } else {
                montoAfectoBruto = montoAfectoBruto.add(montoLinea);
            }

            lineasCalculadas.add(new LineaBoletaCalculada(
                    linea.descripcion().trim(),
                    linea.cantidad(),
                    linea.precioUnitario(),
                    linea.exenta(),
                    montoLinea,
                    normalizarUnidadMedida(linea.unidadMedida())
            ));
        }

        BigDecimal montoNeto = montoAfectoBruto.signum() == 0
                ? CERO
                : montoAfectoBruto.divide(FACTOR_IVA_INCLUIDO, 0, RoundingMode.HALF_UP);

        BigDecimal montoIva = montoAfectoBruto.subtract(montoNeto);
        BigDecimal montoTotal = montoAfectoBruto.add(montoExento);

        return new ResultadoCalculoBoleta(
                tipoDocumento,
                TASA_IVA.movePointRight(2),
                montoNeto,
                montoIva,
                montoExento,
                montoTotal,
                lineasCalculadas
        );
    }

    private void validarSolicitud(TipoDocumentoBoleta tipoDocumento, List<LineaBoleta> lineas) {
        if (tipoDocumento == null) {
            throw new SolicitudBoletaInvalidaException("Debe indicar el tipo de boleta.");
        }
        if (lineas == null || lineas.isEmpty()) {
            throw new SolicitudBoletaInvalidaException(
                    "La boleta debe contener al menos una línea de detalle."
            );
        }
        if (lineas.size() > MAXIMO_LINEAS) {
            throw new SolicitudBoletaInvalidaException(
                    "La boleta no puede superar las 1.000 líneas de detalle."
            );
        }
    }

    private void validarLinea(TipoDocumentoBoleta tipoDocumento, LineaBoleta linea) {
        if (linea == null) {
            throw new SolicitudBoletaInvalidaException("La línea de detalle no puede ser nula.");
        }
        if (linea.descripcion() == null || linea.descripcion().isBlank()) {
            throw new SolicitudBoletaInvalidaException(
                    "La descripción de cada línea es obligatoria."
            );
        }
        if (linea.descripcion().trim().length() > LARGO_MAXIMO_DESCRIPCION) {
            throw new SolicitudBoletaInvalidaException(
                    "La descripción de cada línea no puede superar los 80 caracteres."
            );
        }
        if (linea.cantidad() == null || linea.cantidad().signum() <= 0) {
            throw new SolicitudBoletaInvalidaException(
                    "La cantidad de cada línea debe ser mayor a cero."
            );
        }
        if (linea.cantidad().stripTrailingZeros().scale() > ESCALA_CANTIDAD_MAXIMA) {
            throw new SolicitudBoletaInvalidaException(
                    "La cantidad admite como máximo seis decimales."
            );
        }
        if (linea.precioUnitario() == null || linea.precioUnitario().signum() <= 0) {
            throw new SolicitudBoletaInvalidaException(
                    "El precio unitario debe ser mayor a cero."
            );
        }
        if (linea.precioUnitario().stripTrailingZeros().scale() > 0) {
            throw new SolicitudBoletaInvalidaException(
                    "El precio unitario debe expresarse en pesos enteros."
            );
        }
        if (linea.unidadMedida() != null
                && linea.unidadMedida().trim().length() > LARGO_MAXIMO_UNIDAD_MEDIDA) {
            throw new SolicitudBoletaInvalidaException(
                    "La unidad de medida no puede superar los cuatro caracteres."
            );
        }
        if (tipoDocumento == TipoDocumentoBoleta.EXENTA && !linea.exenta()) {
            throw new SolicitudBoletaInvalidaException(
                    "La boleta tipo 41 solo puede contener líneas exentas o no afectas."
            );
        }
    }

    private String normalizarUnidadMedida(String unidadMedida) {
        return unidadMedida == null || unidadMedida.isBlank()
                ? null
                : unidadMedida.trim();
    }
}
