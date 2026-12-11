package cl.dte.boleta.application;

import cl.dte.boleta.domain.LineaBoleta;
import cl.dte.boleta.domain.ResultadoCalculoBoleta;
import cl.dte.boleta.domain.TipoDocumentoBoleta;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculadoraBoletaTest {

    private final CalculadoraBoleta calculadora = new CalculadoraBoleta();

    @Test
    void calculaBoletaAfectaConIvaIncluido() {
        ResultadoCalculoBoleta resultado = calculadora.calcular(
                TipoDocumentoBoleta.AFECTA,
                List.of(linea("Producto", "1", "1190", false))
        );

        assertEquals(new BigDecimal("1000"), resultado.montoNeto());
        assertEquals(new BigDecimal("190"), resultado.montoIva());
        assertEquals(new BigDecimal("0"), resultado.montoExento());
        assertEquals(new BigDecimal("1190"), resultado.montoTotal());
        assertEquals(39, resultado.tipoDocumento().codigoSii());
    }

    @Test
    void calculaBoletaAfectaConLineasAfectasYExentas() {
        ResultadoCalculoBoleta resultado = calculadora.calcular(
                TipoDocumentoBoleta.AFECTA,
                List.of(
                        linea("Producto afecto", "1", "1190", false),
                        linea("Producto exento", "1", "500", true)
                )
        );

        assertEquals(new BigDecimal("1000"), resultado.montoNeto());
        assertEquals(new BigDecimal("190"), resultado.montoIva());
        assertEquals(new BigDecimal("500"), resultado.montoExento());
        assertEquals(new BigDecimal("1690"), resultado.montoTotal());
    }

    @Test
    void calculaBoletaExentaSinNetoNiIva() {
        ResultadoCalculoBoleta resultado = calculadora.calcular(
                TipoDocumentoBoleta.EXENTA,
                List.of(linea("Servicio exento", "1", "1190", true))
        );

        assertEquals(new BigDecimal("0"), resultado.montoNeto());
        assertEquals(new BigDecimal("0"), resultado.montoIva());
        assertEquals(new BigDecimal("1190"), resultado.montoExento());
        assertEquals(new BigDecimal("1190"), resultado.montoTotal());
        assertEquals(41, resultado.tipoDocumento().codigoSii());
    }

    @Test
    void calculaCantidadFraccionariaRedondeandoElMontoDeLinea() {
        ResultadoCalculoBoleta resultado = calculadora.calcular(
                TipoDocumentoBoleta.AFECTA,
                List.of(linea("Producto por unidad fraccionada", "1.5", "1190", false))
        );

        assertEquals(new BigDecimal("1785"), resultado.lineas().getFirst().montoLinea());
        assertEquals(new BigDecimal("1500"), resultado.montoNeto());
        assertEquals(new BigDecimal("285"), resultado.montoIva());
        assertEquals(new BigDecimal("1785"), resultado.montoTotal());
    }

    @Test
    void rechazaLineaAfectaEnBoletaExenta() {
        assertThrows(
                SolicitudBoletaInvalidaException.class,
                () -> calculadora.calcular(
                        TipoDocumentoBoleta.EXENTA,
                        List.of(linea("Producto afecto", "1", "1190", false))
                )
        );
    }

    @Test
    void rechazaSolicitudSinLineas() {
        assertThrows(
                SolicitudBoletaInvalidaException.class,
                () -> calculadora.calcular(TipoDocumentoBoleta.AFECTA, List.of())
        );
    }

    @Test
    void rechazaCantidadConMasDeSeisDecimales() {
        assertThrows(
                SolicitudBoletaInvalidaException.class,
                () -> calculadora.calcular(
                        TipoDocumentoBoleta.AFECTA,
                        List.of(linea("Producto", "1.1234567", "1190", false))
                )
        );
    }

    @Test
    void rechazaPrecioUnitarioConDecimales() {
        assertThrows(
                SolicitudBoletaInvalidaException.class,
                () -> calculadora.calcular(
                        TipoDocumentoBoleta.AFECTA,
                        List.of(linea("Producto", "1", "1190.50", false))
                )
        );
    }

    private LineaBoleta linea(
            String descripcion,
            String cantidad,
            String precioUnitario,
            boolean exenta
    ) {
        return new LineaBoleta(
                descripcion,
                new BigDecimal(cantidad),
                new BigDecimal(precioUnitario),
                exenta
        );
    }
}
