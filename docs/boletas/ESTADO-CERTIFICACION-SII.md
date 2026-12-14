# Estado de certificación de boletas electrónicas

## Contribuyente y alcance

- Empresa: COMERCIAL MUÑOZ GUTIERREZ SpA.
- RUT: 77.200.308-0.
- Documento en certificación: Boleta Electrónica afecta, tipo 39.
- Set solicitado y descargado: sí.
- Correo de instrucciones del SII recibido: sí.
- Ambiente: certificación y pruebas.

## Instrucciones confirmadas por correo del SII

El SII solicita:

1. Obtener un CAF de boletas electrónicas con un rango de 5 folios.
2. Generar las boletas XML usando la información del set de pruebas y esos folios.
3. Enviar el set completo en un solo archivo (sobre) y el Reporte de Consumo de Folios (RCOF), mediante UPLOAD web o automatizado, en ambiente de certificación.
4. Solicitar la revisión del set informando el track ID del envío.
5. Después del V°B°, realizar la Declaración de Cumplimiento. Si hay observaciones, corregir y repetir el proceso según el diagnóstico del SII.

**Plazo crítico:** el plazo máximo de 24 horas comienza cuando se descargan los folios CAF. No descargar el CAF hasta que la generación XML, el sobre y el RCOF estén preparados y probados para ejecutar el ciclo completo.

El correo también establece que la URL del sitio web para consultar las boletas debe aparecer en las representaciones impresas y estar disponible públicamente antes de la aprobación de la certificación. Esto queda como requisito de producto pendiente: definir y publicar una página de consulta/verificación de boletas antes de solicitar el V°B°.

## Estado de prerrequisitos

| Elemento | Estado | Acción |
|---|---|---|
| Set de pruebas SII | Recibido | Casos documentados en CERTIFICACION-SET-PRUEBAS-SII.md |
| Correo de instrucciones | Recibido | Instrucciones registradas en este documento |
| CAF tipo 39 de certificación (5 folios) | Pendiente | Descargar solo cuando el software esté preparado; confirmar ambiente de certificación |
| Certificado digital vigente | Desconocido | Consultar a la empresa/representante quién lo tiene, titular, vigencia y disponibilidad |
| Signatario autorizado para boletas | Por verificar | Revisar usuarios/firmantes autorizados en SII |
| Generación XML de boletas | Pendiente | Implementar y validar contra formato oficial y set |
| Firma electrónica y timbre TED | Pendiente | Implementar después de verificar certificado y CAF |
| Sobre de envío y RCOF | Pendiente | Implementar y probar antes de descargar CAF |
| Envío y consulta de estado en certificación | Pendiente | Seguir el mecanismo vigente del portal/API SII |
| Página web de consulta de boletas | Pendiente | Definir URL, implementar consulta pública y mostrarla en la representación impresa |
| Solicitud de revisión y track ID | Pendiente | Ejecutar después de los envíos |
| Declaración de Cumplimiento | Pendiente | Solo después del V°B° del SII |

## Certificado digital: verificación requerida

No está confirmado si la empresa posee un certificado digital vigente ni quién lo custodia. Consultar al representante legal y revisar respaldos/equipos de la empresa. Confirmar:

- Titular del certificado.
- Fecha de expiración.
- Que incluya clave privada y que se pueda utilizar para firma.
- Que el titular esté registrado como signatario autorizado para operar boletas.

No almacenar el archivo PFX/P12, contraseñas ni CAF en Git. No enviarlos por correo o chat. Se deben custodiar fuera del repositorio y configurarse mediante secretos/volúmenes protegidos.

## Próxima secuencia técnica

1. Verificar el certificado digital y el registro de signatarios.
2. Implementar generación de XML para los cinco casos y referencias del set.
3. Validar XML con los esquemas y reglas oficiales del SII.
4. Implementar generación del sobre único y RCOF.
5. Definir e implementar la página pública de consulta de boletas y su URL.
6. Preparar el procedimiento operativo para ejecutar los envíos y registrar track ID.
7. Coordinar la descarga del CAF de cinco folios tipo 39 en certificación e iniciar inmediatamente el ciclo de 24 horas.
8. Enviar, solicitar revisión, corregir si corresponde y obtener V°B°.
9. Ejecutar Declaración de Cumplimiento tras la aprobación.

## Seguridad y límites

- Mantener deshabilitada la emisión productiva: `DTE_SII_EMISSION_ENABLED=false`.
- No usar folios de producción durante la certificación.
- No descargar todavía los cinco folios CAF: activa el plazo operativo indicado por el SII.
- El CAF y el certificado digital son credenciales/material criptográfico sensibles; nunca versionarlos en Git.
