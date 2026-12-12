# Contrato de integración de boletas: sistemas comerciales → Ferretería-DTE

**Versión:** 1.2  
**Consumidor inicial:** FerreteríaFC  
**Alcance inicial:** boletas electrónicas afectas tipo 39. Tipo 41 y facturas fuera del flujo inicial.

El contrato completo se mantiene en el repositorio FerreteríaFC en docs/integracion-ferreteria-dte/contrato-ferreteriafc-v1.md.

## Principios obligatorios

1. El emisor se obtiene del cliente de integración autenticado y su configuración DTE; nunca del JSON.
2. source.storeId y source.storeCode se resuelven contra el mapeo autorizado de sucursales.
3. Endpoint de emisión: POST /api/v1/boletas. Consulta: GET /api/v1/boletas/{dteOperationId}.
4. Idempotency-Key estable por registro comercial. Misma clave y mismo contenido devuelve la operación; misma clave y contenido distinto produce HTTP 409.
5. El request inicial declara document.type=39, document.priceBasis=GROSS y currency=CLP.
6. Todas las líneas iniciales deben ser AFFECTED; tipo 41 y exentas quedan para una ampliación futura.
7. Los precios enviados son precios finales con IVA incluido. DTE recalcula neto, IVA y total.
8. HTTP 202 confirma recepción persistida, no aceptación del SII.
9. No asignar folio hasta validar cliente, contribuyente, sucursal, contenido y disponibilidad CAF.
10. Timeout/reintentos no pueden duplicar documentos ni consumir folios adicionales.
11. FerreteríaFC solo habilita solicitud de emisión cuando la venta/pedido está pagado y vigente.
12. Si un pedido se rechaza después de que el SII aceptó la boleta, no se borra ni cancela el DTE: se requiere una nota de crédito electrónica. La nota de crédito queda fuera del alcance inicial; la API debe conservar trazabilidad y no permitir una anulación local silenciosa.

## Configuración de emisor

RUT, razón social, giro y domicilios pertenecen al contribuyente configurado en DTE. No se reciben desde FerreteríaFC. El emisor se resuelve desde la credencial de integración y la configuración interna multiempresa.

En desarrollo, la configuración inicial puede venir de variables de entorno o archivo externo no versionado. En operación multiempresa, la base de datos DTE será la fuente persistente de verdad. Certificados, claves privadas y secretos siempre se almacenan en un gestor de secretos o ubicación protegida, nunca en Git.

## Dependencias previas al endpoint

- Cliente de integración autenticado.
- Asociación cliente → contribuyente emisor.
- Asociación cliente + sucursal origen → sucursal tributaria.
- Persistencia idempotente.
- Validación de contrato y reglas de cálculo GROSS.
- Gestión CAF/folios y trazabilidad.
- Flujo de consulta/reconciliación ante resultados inciertos.

Esta definición no representa un endpoint implementado ni autorización de emisión ante el SII.
