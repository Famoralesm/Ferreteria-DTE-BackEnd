# Certificación de boletas electrónicas: set SII

## Contribuyente y alcance

- Contribuyente: COMERCIAL MUÑOZ GUTIERREZ SpA.
- RUT: 77.200.308-0.
- Documento: boleta electrónica afecta, tipo 39.
- Ambiente: certificación SII.
- Set descargado: SET DE BOLETA ELECTRÓNICA AFECTA.
- Correo de proveedor de software informado en el portal: fm.moralespro@gmail.com.

El set descargado contiene cinco casos. Las referencias deben incorporarse en cada boleta XML como:
- `CodRef`: `SET`.
- `RazonRef`: `CASO-1` hasta `CASO-5`.

## Matriz de escenarios y resultados calculados

Los precios unitarios del set son brutos (IVA incluido) para los ítems afectos. Los resultados siguientes aplican tasa 19%, redondeo HALF_UP a pesos enteros y separación de las líneas exentas.

| Caso | Detalle | Bruto afecto | Neto | IVA | Exento | Total |
|---|---|---:|---:|---:|---:|---:|
| 1 | Cambio de aceite 1 x 19.900; Alineacion y balanceo 1 x 9.900 | 29.800 | 25.042 | 4.758 | 0 | 29.800 |
| 2 | Papel de regalo 17 x 120 | 2.040 | 1.714 | 326 | 0 | 2.040 |
| 3 | Sandwic 2 x 1.500; Bebida 2 x 550 | 4.100 | 3.445 | 655 | 0 | 4.100 |
| 4 | item afecto 1: 8 x 1.590; item exento 2: 2 x 1.000 | 12.720 | 10.689 | 2.031 | 2.000 | 14.720 |
| 5 | Arroz 5 x 700; unidad `Kg` | 3.500 | 2.941 | 559 | 0 | 3.500 |

Los resultados deben contrastarse con la respuesta/validación del SII durante la certificación. No se debe asumir aprobación tributaria solo porque coincidan estos cálculos.

## Reglas especiales del set

1. Respetar literalmente los nombres de los ítems del TXT. Por ejemplo, `Sandwic`, `item afecto 1` y `item exento 2`.
2. Caso 4: una boleta tipo 39 contiene una línea afecta y otra exenta. La exenta no integra la base de IVA.
3. Caso 5: informar `UnmdItem=Kg`. El formato SII define este campo como opcional y de hasta cuatro caracteres; el set lo exige expresamente para este caso.
4. En todas las boletas incluir una referencia con `CodRef=SET` y `RazonRef=CASO-n`.
5. No agregar `IndMntNeto=2`: los precios del set están expresados con IVA incluido.

## Estado de implementación

Implementado en el motor de cálculo:
- Cálculo tipo 39 con precios brutos e IVA 19%.
- Separación de líneas afectas y exentas.
- Conservación de unidad de medida de hasta cuatro caracteres.
- Pruebas unitarias para los cinco escenarios.

Pendiente:
- Modelo completo del DTE y datos de encabezado.
- Referencias XML del set.
- Generación XML `BOLETA` y envoltorio de envío requerido.
- Generación del TED/PDF417 y firma XML con certificado.
- Lectura segura del CAF de certificación, reserva y control transaccional de folios.
- Validación contra XSD oficial y pruebas de firma.
- Upload al ambiente de certificación, consulta de track ID y envío del reporte de consumo de folios.
- Solicitud de revisión y atención de observaciones SII.

## Secuencia oficial de certificación

Según el instructivo SII vigente consultado:
1. Descargar desde el ambiente de certificación el CAF de boletas con la cantidad de folios solicitada por el SII.
2. Construir y subir las boletas electrónicas XML al ambiente de certificación.
3. Construir y subir el Reporte de Consumo de Folios.
4. Solicitar revisión informando el track ID obtenido.

El SII entrega las instrucciones operativas al correo informado al descargar el set. Debemos conservar ese correo y seguir sus cantidades, rutas y requisitos específicos; no se deben inventar ni anticipar folios.

## Integración técnica SII: separación de flujos

- La certificación inicial indicada por el instructivo se realiza mediante los módulos de upload del ambiente de certificación y la solicitud de revisión.
- Para la operación automatizada de boletas, el SII publica documentación técnica REST en https://www4c.sii.cl/bolcoreinternetui/api/ con funcionalidades de semilla/token, envío y consulta de estado.
- La autenticación requiere certificado digital y el mecanismo de autenticación definido por el SII. No se automatizará el login personal de Alexis ni se almacenará su clave tributaria.
- Los endpoints, esquemas de request/response y estados deben implementarse desde la especificación técnica vigente, no copiando endpoints SOAP de factura electrónica.

## Seguridad y límites

- Mantener `DTE_SII_EMISSION_ENABLED=false` hasta completar certificación y habilitación.
- El CAF y la clave privada del certificado nunca se versionan en Git ni se guardan en texto plano en PostgreSQL.
- El folio se reserva solo después de validar configuración, datos y disponibilidad de CAF.
- Una respuesta de recepción técnica no equivale a aceptación final del DTE.
