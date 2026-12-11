# Reglas iniciales de cálculo de boletas

## Referencia normativa

La implementación toma como referencia el documento oficial del SII **Formato Boletas Electrónicas de Ventas y Servicios, versión 4.2, de 8 de septiembre de 2025**.

- Tipo 39: boleta electrónica afecta.
- Tipo 41: boleta electrónica no afecta o exenta.
- El campo `IndMntNeto` indica que los precios de las líneas son netos. Si no se informa, los montos de las líneas afectas se consideran con IVA incluido.
- `MntNeto` se obtiene desde la suma de los valores de las líneas afectas y, cuando no se informa `IndMntNeto`, se divide por 1 más la tasa de IVA.
- `IVA` corresponde al impuesto calculado sobre el monto neto.
- `MntExe` corresponde a la suma de las líneas exentas.
- `MntTotal` corresponde a neto + IVA + exento.

## Decisiones de esta primera implementación

1. Los precios unitarios se reciben en pesos chilenos enteros.
2. La cantidad admite hasta seis decimales para soportar ventas fraccionadas.
3. El monto de cada línea se redondea a peso entero usando HALF_UP.
4. Para el tipo 39 se admiten líneas afectas y exentas en una misma boleta.
5. Para el tipo 41 todas las líneas deben ser exentas o no afectas.
6. La tasa general utilizada en esta primera etapa es 19%.
7. No se consideran todavía descuentos, recargos, impuestos adicionales, montos no facturables ni subtotales informativos.

## Ejemplos de cálculo

### Boleta afecta tipo 39

| Concepto | Monto |
|---|---:|
| Total líneas afectas con IVA incluido | $1.190 |
| Monto neto | $1.000 |
| IVA 19% | $190 |
| Monto exento | $0 |
| Total | $1.190 |

### Boleta afecta con una línea exenta

| Concepto | Monto |
|---|---:|
| Total líneas afectas con IVA incluido | $1.190 |
| Monto neto | $1.000 |
| IVA 19% | $190 |
| Total líneas exentas | $500 |
| Total boleta | $1.690 |

### Boleta exenta tipo 41

| Concepto | Monto |
|---|---:|
| Monto neto | $0 |
| IVA | $0 |
| Monto exento | $1.190 |
| Total | $1.190 |

## Fuera del alcance actual

Este componente solo calcula y valida montos. No asigna folios, no genera XML, no construye TED, no firma documentos y no transmite información al SII. Esas operaciones se implementarán después de incorporar el modelo de emisor, CAF, folios y seguridad de integración.
