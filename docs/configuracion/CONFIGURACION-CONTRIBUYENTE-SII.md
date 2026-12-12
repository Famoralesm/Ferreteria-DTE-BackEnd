# Configuración inicial del contribuyente y ambiente SII

## Estado actual

Esta configuración prepara el servicio para recibir valores por variables de entorno.
No significa que el contribuyente esté registrado, que el certificado esté validado,
que exista autorización del SII ni que la emisión esté implementada.

La emisión permanece deshabilitada por defecto:
`DTE_SII_EMISSION_ENABLED=false`.

## Variables

| Variable | Uso |
|---|---|
| `DTE_SII_ENVIRONMENT` | Ambiente objetivo: `CERTIFICATION` o `PRODUCTION`. |
| `DTE_SII_EMISSION_ENABLED` | Interruptor de seguridad. Mantener en `false` hasta completar certificación y habilitación. |
| `DTE_SII_CERTIFICATE_PATH` | Ruta absoluta al archivo PKCS#12 fuera del repositorio. |
| `DTE_SII_CERTIFICATE_PASSWORD` | Contraseña del certificado. Solo variable/gestor de secretos. |
| `DTE_ISSUER_BOOTSTRAP_ENABLED` | Habilita lectura de datos iniciales de emisor en desarrollo. |
| `DTE_ISSUER_RUT` | RUT del contribuyente emisor. |
| `DTE_ISSUER_BUSINESS_NAME` | Razón social. |
| `DTE_ISSUER_BUSINESS_ACTIVITY` | Giro registrado ante el SII. |
| `DTE_ISSUER_ADDRESS` | Domicilio tributario. |
| `DTE_ISSUER_COMMUNE` | Comuna tributaria. |
| `DTE_ISSUER_CITY` | Ciudad tributaria. |

La conexión PostgreSQL usa `DB_URL`, `DB_USERNAME` y `DB_PASSWORD`.

## Preparación local

1. Copiar `.env.example` a `.env`.
2. Completar las variables locales sin compartir el archivo.
3. Guardar el certificado PKCS#12 en una carpeta protegida fuera del repositorio.
4. No activar `DTE_ISSUER_BOOTSTRAP_ENABLED` hasta completar y verificar los datos tributarios.
5. Mantener `DTE_SII_EMISSION_ENABLED=false`.

Spring Boot no carga automáticamente un archivo `.env` por el solo hecho de existir.
Las variables deben exportarse en la terminal, configurarse en el entorno de ejecución
del IDE o cargarse mediante un mecanismo local seguro.

## Decisión arquitectónica

Las variables de bootstrap son transitorias para desarrollo de un emisor inicial.
La solución multiempresa debe persistir contribuyentes, sucursales tributarias,
asociaciones de sucursal comercial y configuración de autorización en PostgreSQL.
FerreteríaFC no debe enviar ni elegir el RUT emisor en el request: se resuelve
desde la credencial de integración.

El certificado y su contraseña no deben guardarse en tablas de configuración en
texto plano ni versionarse. La ruta/contraseña aquí son una preparación de
configuración; falta implementar la carga segura y el uso criptográfico del
certificado en el flujo de firma.

## Pendientes antes de habilitar emisión

- Confirmar si San Francisco y Sánchez comparten RUT emisor.
- Completar y validar razón social, giro y domicilio tributario del contribuyente.
- Registrar los datos de cada sucursal tributaria y su correspondencia con la sucursal comercial.
- Obtener/validar certificado digital y su titularidad.
- Incorporar CAF, control de folios y autorización/habilitación del SII.
- Implementar firma, TED/XML, envío, consulta y reconciliación.
- Completar el proceso de certificación exigido por el SII antes de producción.

No cambiar el interruptor de emisión a `true` como sustituto de esos requisitos.
