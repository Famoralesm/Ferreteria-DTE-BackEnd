package cl.dte.boleta.domain;

/**
 * Tipos de boleta electrónica contemplados en la primera etapa.
 */
public enum TipoDocumentoBoleta {

    AFECTA(39),
    EXENTA(41);

    private final int codigoSii;

    TipoDocumentoBoleta(int codigoSii) {
        this.codigoSii = codigoSii;
    }

    public int codigoSii() {
        return codigoSii;
    }
}
