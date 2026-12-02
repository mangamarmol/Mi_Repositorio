# Roadmap (active backlog)

## Block A — Backend

- 📋 **APP2** (deps: APP1) **No existe la aplicación Spring Boot que sirva la API de registro** — Hace falta un esqueleto que arranque, conecte a PostgreSQL y exponga un health check antes de añadir lógica de negocio. → §APP2
- 📋 **APP3** (deps: APP2) **La base de datos no tiene tabla donde guardar los usuarios registrados** — El esquema debe versionarse con Flyway desde el primer cambio para que cualquier entorno se reconstruya igual. → §APP3
- 📋 **APP4** (deps: APP3) **Un visitante no puede darse de alta: la API no acepta registros** — Es el caso de uso central del producto y lo que el formulario público necesita para funcionar. → §APP4
- 📋 **APP6** (deps: APP4) **Un email repetido o un dato inválido devuelve un error genérico que el formulario no puede mostrar** — El frontend necesita códigos y cuerpos de error estables para explicar al usuario qué campo corregir. → §APP6
- 📋 **APP7** (deps: APP6) **Nada comprueba el registro contra un PostgreSQL real con las migraciones aplicadas** — Los tests con mocks no detectan fallos de migración, del índice único ni de mapeo JPA, que son los riesgos reales de esta API. → §APP7
- 📋 **APP8** (deps: APP4, APP5) **Un administrador no puede consultar los usuarios registrados de forma segura** — El listado contiene datos personales, así que solo debe servirse a tokens de Keycloak con el rol admin. → §APP8
- 📋 **APP9** (deps: APP8) **Un administrador no puede eliminar un registro cuando el usuario lo solicita** — Atender solicitudes de supresión de datos personales es una obligación y hoy requeriría tocar la base de datos a mano. → §APP9

## Block B — Frontend

- 📋 **APP10** (deps: —) **No existe la aplicación React donde vivan el formulario público y el área de administración** — Formulario y administración comparten proyecto, enrutado y cliente HTTP, que conviene fijar una vez antes de construir pantallas. → §APP10
- 📋 **APP11** (deps: APP10, APP4) **Un visitante no tiene ninguna pantalla donde registrarse** — Es la cara pública del producto y lo que convierte el endpoint de registro en algo que un usuario real puede usar. → §APP11
- 📋 **APP12** (deps: APP11, APP6) **El formulario no explica al usuario por qué el servidor rechazó su registro** — Sin mostrar el email duplicado o el campo inválido, el usuario reintenta a ciegas o abandona. → §APP12
- 📋 **APP13** (deps: APP10, APP5) **Cualquiera puede abrir el área de administración sin identificarse** — Las rutas de administración deben exigir login en Keycloak y obtener el token que la API protegida va a pedir. → §APP13
- 📋 **APP14** (deps: APP13, APP8) **Un administrador identificado no ve la lista de usuarios registrados** — Consultar los registros es el propósito del área de administración y la primera pantalla que se usa tras el login. → §APP14
- 📋 **APP15** (deps: APP14, APP9) **Desde el área de administración no se puede eliminar un usuario** — Las solicitudes de supresión deben poder atenderse desde la interfaz, con confirmación para evitar borrados accidentales. → §APP15

## Block C — Entorno y entrega

- 📋 **APP1** (deps: —) **No hay base de datos PostgreSQL local contra la que desarrollar la API** — Todo lo demás necesita una base de datos reproducible levantada con docker compose y configurada por variables de entorno. → §APP1
- 📋 **APP5** (deps: APP1) **No hay servidor de identidad con el que autenticar a los administradores** — El área de administración y la protección de la API dependen de un Keycloak reproducible con realm, cliente y rol ya configurados. → §APP5
- 📋 **APP16** (deps: APP2, APP10) **La API y el frontend solo se ejecutan desde el entorno de desarrollo, no como contenedores** — Para levantarlo todo con docker compose, cada aplicación necesita una imagen propia construida de forma reproducible. → §APP16
- 📋 **APP17** (deps: APP16, APP5) **El sistema completo no arranca con un solo docker compose up en un equipo limpio** — Es el criterio de entrega del proyecto: base de datos, Keycloak, API y frontend deben arrancar en orden y quedar listos sin pasos manuales. → §APP17

## Non-goals
