# Emisión de boletas electrónicas

## Alcance inicial

Este proyecto implementará una API independiente para emitir boletas electrónicas ante el Servicio de Impuestos Internos (SII), comenzando por:

- Boleta electrónica afecta (DTE tipo 39).
- Boleta electrónica exenta o no afecta (DTE tipo 41).

La API será multiempresa: cada contribuyente emisor tendrá su propia configuración tributaria, CAF, certificados y correlativos. Los sistemas comerciales consumidores, inicialmente FerreteríaFC, enviarán los datos de la venta; la API será responsable de validar, construir, firmar, transmitir y mantener la trazabilidad del DTE.

## Criterios de implementación

1. No asignar folios ni generar documentos tributarios hasta validar los datos y la autorización del emisor.
2. Mantener aislados los datos, certificados, CAF y folios de cada emisor.
3. Calcular y validar los montos tributarios en el backend; no confiar en totales calculados por el frontend.
4. Persistir el documento y su trazabilidad antes de ejecutar operaciones externas que puedan ser reintentadas.
5. Implementar primero el ambiente de certificación del SII y pasar a producción solo después de completar las pruebas y autorizaciones correspondientes.
6. No incorporar facturas electrónicas en esta primera etapa.

## Etapas técnicas

1. Configuración del proyecto, ambientes y persistencia.
2. Modelo multiempresa y configuración tributaria del emisor.
3. Recepción y validación de ventas para boletas 39 y 41.
4. Gestión segura de CAF, folios y generación del XML según los esquemas oficiales vigentes.
5. Generación de TED y firma electrónica.
6. Envío al SII, consulta de estado y manejo de respuestas.
7. Resumen de Ventas Diarias y trazabilidad operacional.
8. Pruebas de certificación y preparación para producción.

## Regla de seguridad

Los certificados privados, claves y archivos CAF no deben incorporarse al repositorio ni registrarse en logs. Deben administrarse mediante configuración segura y almacenamiento protegido.
