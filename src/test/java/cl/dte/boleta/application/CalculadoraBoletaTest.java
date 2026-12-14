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
    void setSiiCaso1CalculaDosServiciosAfectos() {
        ResultadoCalculoBoleta resultado = calculadora.calcular(
                TipoDocumentoBoleta.AFECTA,
                List.of(
                        linea("Cambio de aceite", "1", "19900", false),
                        linea("Alineacion y balanceo", "1", "9900", false)
                )
        );

        assertEquals(new BigDecimal("25042"), resultado.montoNeto());
        assertEquals(new BigDecimal("4758"), resultado.montoIva());
        assertEquals(new BigDecimal("0"), resultado.montoExento());
        assertEquals(new BigDecimal("29800"), resultado.montoTotal());
    }

    @Test
    void setSiiCaso2CalculaPapelDeRegalo() {
        ResultadoCalculoBoleta resultado = calculadora.calcular(
                TipoDocumentoBoleta.AFECTA,
                List.of(linea("Papel de regalo", "17", "120", false))
        );

        assertEquals(new BigDecimal("1714"), resultado.montoNeto());
        assertEquals(new BigDecimal("326"), resultado.montoIva());
        assertEquals(new BigDecimal("2040"), resultado.montoTotal());
    }

    @Test
    void setSiiCaso3CalculaSandwichYBebida() {
        ResultadoCalculoBoleta resultado = calculadora.calcular(
                TipoDocumentoBoleta.AFECTA,
                List.of(
                        linea("Sandwic", "2", "1500", false),
                        linea("Bebida", "2", "550", false)
                )
        );

        assertEquals(new BigDecimal("3445"), resultado.montoNeto());
        assertEquals(new BigDecimal("655"), resultado.montoIva());
        assertEquals(new BigDecimal("4100"), resultado.montoTotal());
    }

    @Test
    void setSiiCaso4SeparaServicioAfectoYExento() {
        ResultadoCalculoBoleta resultado = calculadora.calcular(
                TipoDocumentoBoleta.AFECTA,
                List.of(
                        linea("item afecto 1", "8", "1590", false),
                        linea("item exento 2", "2", "1000", true)
                )
        );

        assertEquals(new BigDecimal("10689"), resultado.montoNeto());
        assertEquals(new BigDecimal("2031"), resultado.montoIva());
        assertEquals(new BigDecimal("2000"), resultado.montoExento());
        assertEquals(new BigDecimal("14720"), resultado.montoTotal());
    }

    @Test
    void setSiiCaso5ConservaUnidadDeMedidaKg() {
        ResultadoCalculoBoleta resultado = calculadora.calcular(
                TipoDocumentoBoleta.AFECTA,
                List.of(linea("Arroz", "5", "700", false, "Kg"))
        );

        assertEquals(new BigDecimal("2941"), resultado.montoNeto());
        assertEquals(new BigDecimal("559"), resultado.montoIva());
        assertEquals(new BigDecimal("3500"), resultado.montoTotal());
        assertEquals("Kg", resultado.lineas().getFirst().unidadMedida());
    }

    @Test
    void rechazaUnidadDeMedidaQueSuperaCuatroCaracteres() {
        assertThrows(
                SolicitudBoletaInvalidaException.class,
                () -> calculadora.calcular(
                        TipoDocumentoBoleta.AFECTA,
                        List.of(linea("Producto", "1", "1190", false, "KILOS"))
                )
        );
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
        return linea(descripcion, cantidad, precioUnitario, exenta, null);
    }

    private LineaBoleta linea(
            String descripcion,
            String cantidad,
            String precioUnitario,
            boolean exenta,
            String unidadMedida
    ) {
        return new LineaBoleta(
                descripcion,
                new BigDecimal(cantidad),
                new BigDecimal(precioUnitario),
                exenta,
                unidadMedida
        );
    }
}
