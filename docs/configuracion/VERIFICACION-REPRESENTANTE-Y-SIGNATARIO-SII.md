# Verificación de representante legal y signatarios de boletas SII

## Objetivo

Comprobar por separado:

1. Que la persona que actúa por COMERCIAL MUÑOZ GUTIERREZ SpA tiene facultades de representación vigentes.
2. Que esa persona está registrada en el SII con los permisos necesarios para firmar y enviar boletas electrónicas.

Ser representante legal no sustituye la revisión de los permisos de usuario/signatario registrados en el SII.

## Contribuyente en revisión

- Razón social: COMERCIAL MUÑOZ GUTIERREZ SpA.
- RUT: 77.200.308-0.
- Representante identificado en los antecedentes societarios revisados: Alexis Yonatan Muñoz Lagos.
- Ambiente de trabajo: certificación SII.
- Alcance: boleta electrónica afecta tipo 39.

## A. Verificar representación legal

1. Ingresar al Registro de Empresas y Sociedades: https://www.registrodeempresasysociedades.cl/
2. Buscar la sociedad por RUT 77.200.308-0.
3. Obtener el Estatuto actualizado y revisar el apartado de administración y representación.
4. Confirmar nombre, RUT, facultades y vigencia de la designación.
5. Conservar el documento como respaldo interno, sin publicarlo en el repositorio si contiene datos personales innecesarios.

La consulta societaria acredita facultades de representación. No acredita por sí sola los permisos de firma registrados en el portal de boletas del SII.

## B. Verificar usuario administrador y signatario en SII

La revisión debe realizarla Alexis desde su propia sesión autenticada. No solicitar ni compartir su Clave Tributaria, ClaveÚnica o contraseña del certificado.

Ruta indicada por la guía oficial del SII:

1. Abrir https://www.sii.cl/servicios_online/1039-3532.html
2. Entrar al sistema de emisión de Boletas Electrónicas SII.
3. Seleccionar «Modificar usuarios autorizados».
4. Entrar a «Mantención de usuarios».
5. Autenticarse con las credenciales personales de Alexis.
6. Ingresar el RUT de la empresa: 77.200.308-0.
7. Consultar la tabla de usuarios autorizados.

En la tabla revisar, como mínimo, las columnas:

- RUT y nombre del usuario.
- Usuario administrador.
- Firmar documentos.
- Enviar documentos.
- Solicitar folios.
- Anular folios.

Para la persona que firmará boletas desde el sistema propio, confirmar que esté registrada y que tenga el permiso «Firmar documentos». Para el flujo operativo también debe revisarse el permiso «Enviar documentos» según la modalidad de envío habilitada.

No modificar usuarios ni permisos durante esta comprobación. Primero registrar qué aparece y resolver cualquier diferencia con el representante/administrador.

## C. Evidencia mínima que debe confirmarse

- [ ] Estatuto actualizado identifica a Alexis y sus facultades de representación.
- [ ] Alexis puede acceder al mantenimiento de usuarios de boletas de la empresa.
- [ ] La tabla muestra a Alexis con su RUT correcto.
- [ ] Se identifica quién tiene perfil de usuario administrador.
- [ ] Se confirma qué usuario tiene permiso de firma.
- [ ] Se confirma qué usuario tiene permiso de envío.
- [ ] Se confirma el proveedor de software informado al SII y si corresponde actualizarlo para el sistema propio.

No enviar capturas que expongan claves, códigos de autenticación, certificados ni datos personales que no sean necesarios. Para compartir el resultado basta indicar los nombres de columnas/permisos y si están habilitados.

## D. Consideraciones para Ferretería DTE

- El certificado digital es personal y debe corresponder al titular que firma.
- El certificado debe estar vigente y permitir uso de clave privada para firma criptográfica.
- La autorización de usuario/signatario en el SII es independiente de la existencia del archivo PFX/P12.
- No guardar certificados, contraseñas, CAF ni claves tributarias en GitHub, logs o tablas de texto plano.
- Mantener `DTE_SII_EMISSION_ENABLED=false` hasta completar certificación y autorización.
- No descargar CAF de certificación hasta tener lista la generación, firma, envío y control de folios: el correo del SII indicó un plazo de 24 horas desde la descarga de folios.

## Fuentes oficiales

- Portal Boleta de ventas y servicios electrónica: https://www.sii.cl/servicios_online/1039-3532.html
- Guía SII para agregar o modificar usuarios autorizados: https://www.sii.cl/ayudas/boleta_electronica/agregar_o_modificar_usuarios_autorizados_del_sistema_de_emision_de_boletas.pdf
- FAQ SII sobre autorización de usuarios para emitir boletas: https://www.sii.cl/preguntas_frecuentes/bol_electr_vtas_serv/001_380_7809.htm
- FAQ SII sobre obligaciones del emisor y registro de signatarios: https://www.sii.cl/preguntas_frecuentes/bol_electr_vtas_serv/001_380_6566.htm
