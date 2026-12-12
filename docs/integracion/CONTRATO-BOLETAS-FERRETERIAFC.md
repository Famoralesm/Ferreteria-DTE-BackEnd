# Contrato de integración de boletas: sistemas comerciales → Ferretería-DTE

**Versión:** 1.1  
**Consumidor inicial:** FerreteríaFC  
**Alcance:** boletas electrónicas tipo 39 y 41. Facturas fuera de alcance.

El contrato completo, con responsabilidades, autenticación, mapeo de contribuyente/sucursal, idempotencia, request/response JSON, estados, errores HTTP, reglas tributarias y pendientes de negocio, se mantiene inicialmente en el repositorio FerreteríaFC en:

- docs/integracion-ferreteria-dte/contrato-ferreteriafc-v1.md
- Versión de contrato: 1.1

## Principios obligatorios para implementar la API

1. El emisor se obtiene del cliente de integración autenticado y su configuración en DTE. Nunca del JSON recibido.
2. La sucursal de origen se identifica mediante source.storeId y source.storeCode, y se resuelve contra un mapeo autorizado para ese cliente y contribuyente.
3. El endpoint de emisión será POST /api/v1/boletas; la consulta será GET /api/v1/boletas/{dteOperationId}.
4. La cabecera Idempotency-Key será estable por registro comercial. Una misma clave y mismo contenido devuelve la operación existente; misma clave con contenido distinto produce conflicto HTTP 409.
5. FerreteríaFC envía líneas históricas con descripción, cantidad, unidad, precio unitario y tratamiento AFFECTED o EXEMPT.
6. El request declara explícitamente document.type (39/41), document.priceBasis (GROSS/NET) y moneda CLP.
7. DTE recalcula todos los montos y no confía en los totales del consumidor.
8. El HTTP 202 confirma recepción técnica persistida, no aceptación del SII.
9. No asignar folio hasta validar emisor, sucursal, CAF disponible y contenido de la solicitud.
10. La emisión y los reintentos deben conservar trazabilidad y no duplicar documentos ni consumir folios adicionales.

## Dependencias previas

Antes de implementar el endpoint deben existir:
- Modelo de cliente de integración autenticado.
- Asociación cliente → contribuyente emisor.
- Asociación cliente + sucursal origen → sucursal tributaria.
- Persistencia idempotente de solicitudes.
- Validación de los datos y reglas del contrato.
- Gestión CAF/folios antes de habilitar cualquier emisión real.

**Nota:** la versión 1.1 es una definición de interfaz. No representa todavía un endpoint implementado ni una autorización de emisión ante el SII.
