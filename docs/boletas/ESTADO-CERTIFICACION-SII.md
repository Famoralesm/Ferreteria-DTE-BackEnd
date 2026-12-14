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

1. Obtener un CAF de boletas electrónicas que contenga un rango de 5 folios.
2. Generar las boletas XML con la información del set de pruebas y esos folios.
3. Enviar el set completo en un solo archivo (sobre) y el Reporte de Consumo de Folios (RCOF), mediante UPLOAD web o automatizado, en ambiente de certificación.
4. Solicitar la revisión del set informando el track ID del envío.
5. Después del V°B°, realizar la Declaración de Cumplimiento. Si hay observaciones, corregir y repetir el proceso según el diagnóstico del SII.

**Plazo crítico:** el plazo máximo de 24 horas comienza cuando se descargan los folios CAF. No descargar el CAF hasta que la generación XML, el sobre y el RCOF estén preparados y probados para ejecutar el ciclo completo.

El correo también establece que la URL del sitio web para consultar las boletas debe aparecer en las representaciones impresas y estar disponible públicamente antes de la aprobación de la certificación. Se debe definir, implementar y publicar una página de consulta/verificación antes de solicitar el V°B°.

## Estado de prerrequisitos

| Elemento | Estado | Acción |
|---|---|---|
| Set de pruebas SII | Recibido | Cinco casos documentados en CERTIFICACION-SET-PRUEBAS-SII.md |
| Correo de instrucciones | Recibido | Instrucciones registradas aquí |
| CAF tipo 39 de certificación (5 folios) | Pendiente | Descargar solo cuando software y operación estén preparados |
| Certificado digital vigente | Desconocido | Investigar con representante y proveedor del software actual |
| Signatario autorizado para boletas | Por verificar | Revisar en SII la mantención de usuarios/signatarios |
| Generación XML | Pendiente | Implementar y validar contra formato oficial y set |
| Firma electrónica y TED | Pendiente | Implementar y probar con certificado y CAF de certificación |
| Sobre único de envío | Pendiente | Implementar y validar estructura |
| RCOF | Pendiente | Implementar generación, consistencia y envío |
| Envío y consulta de estado | Pendiente | Seguir mecanismo vigente de certificación |
| Página pública de consulta | Pendiente | Definir URL, implementar consulta y mostrarla en representación impresa |
| Track ID y solicitud de revisión | Pendiente | Registrar y solicitar revisión tras envíos |
| Declaración de Cumplimiento | Pendiente | Solo después del V°B° del SII |

## Certificado digital: qué se puede revisar en el SII y qué no

La hipótesis de que el software actual emite boletas y, por tanto, necesariamente existe un certificado digital accesible para la empresa **no está demostrada**. El proveedor puede operar con un certificado de un firmante autorizado, con custodia externa o con un mecanismo de firma administrado por él. Que el software emita boletas no demuestra que la empresa tenga el archivo PFX/P12 ni su contraseña.

El SII sí permite revisar la información de usuarios y firmantes autorizados de la empresa desde las opciones de administración/mantención de usuarios de boleta electrónica. Ahí debemos confirmar quién está habilitado como signatario. La normativa exige informar al SII los signatarios autorizados y mantener actualizado al proveedor de software.

La consulta de usuarios/signatarios **no equivale a consultar un inventario de archivos PFX/P12**. El certificado es adquirido a un proveedor y su archivo/clave privada normalmente se conserva en el equipo o sistema de custodia correspondiente. El SII puede exigir que el representante o signatario tenga certificado vigente, pero no debemos asumir que el portal permitirá recuperar un archivo o contraseña privada.

### Verificación operativa con Alexis y proveedor actual

1. Ingresar al SII con un usuario autorizado de COMERCIAL MUÑOZ GUTIERREZ SpA.
2. Abrir Boleta electrónica de ventas y servicios y localizar Mantención de usuarios/usuarios autorizados.
3. Registrar quiénes aparecen como signatarios o firmantes autorizados; no compartir claves.
4. Consultar al proveedor del software actual:
   - quién firma electrónicamente las boletas de la empresa;
   - si utiliza certificado propio del contribuyente o firma/custodia administrada;
   - titular del certificado utilizado y fecha de vencimiento;
   - si el certificado está bajo custodia del proveedor o de la empresa;
   - si pueden entregar una copia exportable PFX/P12 o si debemos contratar uno propio;
   - cómo revocar o retirar accesos al terminar el servicio, si corresponde.
5. Revisar con Alexis y la empresa los equipos y respaldos donde podría estar el certificado.
6. Si no se encuentra o no se puede recuperar de forma segura, adquirir un certificado digital nuevo a un proveedor acreditado y registrar al titular como signatario autorizado, según las opciones y requisitos vigentes del SII.

**Credenciales de acceso y certificado son cosas distintas:** recuperar o restablecer la Clave Tributaria permite autenticarse en el portal, pero no reconstruye la clave privada de un certificado perdido. No pedir ni enviar contraseñas, PFX/P12 o CAF por este repositorio/chat.

## Requisitos técnicos y de prueba de certificación

### A. Preparación de los cinco documentos

- Generar exactamente cinco boletas tipo 39, una por cada caso del set.
- Usar un folio distinto de los cinco folios del CAF de certificación.
- Incluir referencia al caso en cada XML: `CodRef=SET` y `RazonRef=CASO-1` hasta `CASO-5`, según el caso.
- Caso 1: Cambio de aceite 1 × $19.900 y Alineación y balanceo 1 × $9.900.
- Caso 2: Papel de regalo 17 × $120.
- Caso 3: Sándwich 2 × $1.500 y Bebida 2 × $550.
- Caso 4: ítem afecto 1, cantidad 8 × $1.590; ítem exento 2, cantidad 2 × $1.000. El primer ítem es servicio afecto y el segundo servicio exento.
- Caso 5: Arroz 5 × $700, unidad de medida `Kg`.
- Los precios unitarios informados en el set se tratan como brutos con IVA incluido para ítems afectos, salvo que el formato/instrucción específica del SII indique otra cosa.
- Validar los totales calculados contra los casos documentados y contra la respuesta/diagnóstico del SII; no dar por aprobados los cálculos solo por pasar pruebas unitarias.

### B. Validaciones de XML y firma

- Validar estructura y namespaces contra XSD oficial vigente de boletas.
- Validar campos obligatorios, longitudes, tipos de documento y montos.
- Firmar los XML con el certificado de un signatario autorizado.
- Construir y validar TED/timbre electrónico con datos del CAF correcto.
- Verificar correspondencia entre RUT emisor, tipo de documento, folio, fecha, montos y CAF.
- Probar certificado vencido, contraseña incorrecta, alias/clave privada ausente y firmante no autorizado; todos deben fallar de forma segura, sin consumir folios.
- No registrar contraseñas, claves privadas, XML con datos sensibles innecesarios ni contenido del CAF en logs.

### C. Sobre, RCOF y envío

- Empaquetar las cinco boletas en un único sobre según el formato oficial.
- Generar RCOF correspondiente a los folios y movimientos reales del set.
- Comprobar que el RCOF concuerde con los folios utilizados, anulados y emitidos.
- Validar el XML del sobre y el RCOF antes de enviar.
- Enviar ambos en ambiente de certificación por el mecanismo aceptado por el SII.
- Guardar track ID, fecha/hora, ambiente, resultado y diagnóstico de validación.
- Consultar estado del envío y manejar recepción técnica distinta de aceptación tributaria.
- Solicitar revisión del set en el portal informando el track ID.
- Corregir observaciones y repetir según instrucciones del SII.

### D. Representación impresa y consulta

- Generar representación gráfica de cada boleta.
- Incluir TED/PDF417 según especificación.
- Incluir URL pública de consulta/verificación de boletas, tal como exige el correo.
- Publicar la página y verificar que esté disponible desde Internet antes de solicitar aprobación.
- Evitar exponer datos personales o permitir enumeración de folios; la consulta debe usar un identificador/credencial de verificación no predecible y mostrar solo los datos autorizados.

### E. Seguridad y operación

- Mantener deshabilitada la emisión productiva: `DTE_SII_EMISSION_ENABLED=false`.
- Separar estrictamente ambientes de certificación y producción.
- No usar folios de producción durante certificación.
- No descargar todavía los cinco folios CAF: activa el plazo operativo de 24 horas informado por SII.
- Custodiar CAF y PFX/P12 fuera de Git, mediante secretos/volúmenes protegidos y acceso restringido.
- Restringir la descarga, uso y respaldo de folios; mantener trazabilidad y control de concurrencia para evitar reutilizar un folio.
- Ante timeout de envío, consultar/reconciliar el estado antes de reenviar para evitar duplicidad.
- Conservar XML, respuestas y registros requeridos por normativa durante los plazos legales aplicables.

## Próxima secuencia de trabajo

1. Verificar en SII los signatarios autorizados y el proveedor de software informado.
2. Consultar al proveedor actual quién firma las boletas y cómo custodia el certificado.
3. Confirmar si existe un certificado vigente y accesible; si no, gestionar uno nuevo y registrarlo.
4. Implementar XML, validación XSD, firma y TED.
5. Implementar sobre único, RCOF, envío y consulta de estado.
6. Implementar/publicar consulta web y representación impresa.
7. Ejecutar pruebas internas completas sin consumir folios reales del set.
8. Coordinar la descarga del CAF de cinco folios tipo 39 en certificación e iniciar inmediatamente el ciclo de 24 horas.
9. Enviar, solicitar revisión, corregir si corresponde y obtener V°B°.
10. Ejecutar Declaración de Cumplimiento tras la aprobación.

## Fuentes oficiales consultadas

- SII, obligaciones de emisores de boletas y signatarios: https://www.sii.cl/preguntas_frecuentes/bol_electr_vtas_serv/001_380_6566.htm
- SII, menú de boleta electrónica y mantención de usuarios: https://www.sii.cl/servicios_online/1039-3532.html
- SII, guía de certificación de boletas: https://www.sii.cl/factura_electronica/guia_emitir_boleta_servicio.htm
- SII, instalación y utilización de certificado digital: https://www.sii.cl/como_se_hace_para/instalacion_utilizacion_certificado_digital.pdf

## Seguridad y límites

- No almacenar PFX/P12, contraseñas ni CAF en Git.
- No solicitar credenciales tributarias personales por chat.
- La empresa aún no ha confirmado titular, vigencia ni custodia del certificado.
- La existencia de un software de boletas en uso no prueba que la empresa tenga el archivo del certificado disponible.
