# Improvements

## Block A — Backend

### §APP2 Esqueleto Spring Boot

Proyecto en `api/` (Maven, Java 21, Spring Boot 3) con web, validation, data-jpa,
flyway, actuator y el driver de PostgreSQL. La conexión se lee de variables de entorno
con los mismos nombres que `.env.example`. Hecho cuando `./mvnw spring-boot:run` contra
el postgres del compose responde `UP` en `/actuator/health` y `./mvnw test` pasa.

### §APP3 Migración Flyway V1 de usuarios

`V1__crear_tabla_usuarios.sql` con `id` (uuid), `nombre`, `apellidos`, `email` con
índice único en minúsculas, `telefono` opcional, `acepta_privacidad` y `fecha_alta`.
Entidad JPA y repositorio con `ddl-auto=validate`, de modo que Hibernate falle si
entidad y esquema divergen. Hecho cuando la aplicación arranca contra una base vacía y
Flyway aplica la migración.

### §APP4 Endpoint público de registro

`POST /api/registros` sin autenticación, con DTO validado por Bean Validation (email
válido, nombre obligatorio, aceptación de privacidad a `true`). Guarda el email
normalizado en minúsculas y devuelve `201` con la ubicación del recurso. Sin exponer la
entidad directamente. Hecho cuando un test de controlador cubre el alta correcta y CORS
permite el origen del frontend en desarrollo.

### §APP6 Errores de registro uniformes

`@RestControllerAdvice` que traduce errores de validación a `400` y el email duplicado
(violación del índice único o comprobación previa) a `409`, ambos en formato
`ProblemDetail` con la lista de campos afectados. Hecho cuando hay tests para el `400`
con varios campos, el `409` por email repetido con distinta capitalización, y ningún
error filtra trazas de pila.

### §APP7 Tests de integración con Testcontainers

`@SpringBootTest` con Testcontainers PostgreSQL (misma versión que el compose) y
`@ServiceConnection`. Cubre alta correcta, persistencia, `409` por duplicado y `400` por
validación, recorriendo HTTP de extremo a extremo. Hecho cuando `./mvnw verify` levanta
el contenedor, aplica Flyway desde cero y pasa sin depender del compose.

### §APP8 API de administración protegida

Spring Security como resource server JWT apuntando al `issuer-uri` del realm, con un
conversor que mapea `realm_access.roles` a autoridades. `/api/registros` sigue público;
`/api/admin/**` exige `ROLE_admin`. `GET /api/admin/usuarios` devuelve una página
ordenada por fecha de alta con búsqueda opcional por email. Hecho cuando hay tests para
`401` sin token, `403` sin rol y `200` con rol.

### §APP9 Borrado de usuarios desde administración

`DELETE /api/admin/usuarios/{id}` protegido con el mismo rol: `204` si existía, `404` si
no. Se registra en log quién borró qué id (el `sub` del token), sin volcar datos
personales. Hecho cuando hay tests de borrado, de id inexistente y de acceso sin rol.

## Block B — Frontend

### §APP10 Esqueleto React

Proyecto en `web/` con Vite, React y TypeScript, React Router con dos zonas (`/` pública
y `/admin`), un cliente HTTP con la URL base por variable `VITE_API_URL` y proxy de Vite
a `/api` en desarrollo. ESLint y Vitest configurados. Hecho cuando `npm run dev`, `npm
run build`, `npm run lint` y `npm test` funcionan sobre las dos rutas vacías.

### §APP11 Formulario público de registro

Formulario en `/` con los mismos campos y reglas que el DTO del backend (validación en
cliente, casilla de privacidad obligatoria), botón deshabilitado mientras se envía y
pantalla de confirmación tras el `201`. Accesible: etiquetas asociadas, foco en el
primer error. Hecho cuando hay tests de componente para validación y envío correcto con
la API simulada.

### §APP12 Errores del servidor en el formulario

Leer el `ProblemDetail` de la API: un `400` pinta cada mensaje junto a su campo, un
`409` marca el email como ya registrado, y un error de red o `5xx` muestra un aviso
general con opción de reintentar sin perder lo escrito. Hecho cuando hay tests de
componente para los tres casos.

### §APP13 Login de administración con Keycloak

`keycloak-js` con flujo de código y PKCE contra el cliente `registro-admin`;
inicialización perezosa solo al entrar en `/admin`, para no cargar Keycloak en la página
pública. Ruta protegida que redirige al login, comprueba el rol `admin`, refresca el
token antes de caducar y ofrece cerrar sesión. El cliente HTTP añade el `Bearer` a las
llamadas de `/api/admin`. Hecho cuando el usuario de prueba entra y uno sin rol ve un
aviso de acceso denegado.

### §APP14 Listado de usuarios en administración

Tabla paginada que consume `GET /api/admin/usuarios`: nombre, email, teléfono y fecha de
alta, con búsqueda por email y paginación controlada por el servidor. Estados de carga,
vacío y error, y vuelta al login si la API responde `401`. Hecho cuando hay tests de
componente para la tabla con datos, vacía y con error.

### §APP15 Borrado de usuarios en la interfaz

Acción de eliminar por fila con diálogo de confirmación que muestra el email afectado.
Tras el `204` la fila desaparece y se avisa del éxito; un `404` refresca la lista. Hecho
cuando hay tests de componente para confirmar, cancelar y error.

## Block C — Entorno y entrega

### §APP1 PostgreSQL en docker compose

Primer commit del entorno: un `docker-compose.yml` con el servicio `postgres` (imagen
fija, volumen con nombre, healthcheck con `pg_isready`) y un `.env.example` con usuario,
contraseña y nombre de base de datos. El `.env` real queda en `.gitignore`. Hecho cuando
`docker compose up -d postgres` deja el contenedor en estado healthy y se puede conectar
con `psql`.

### §APP5 Keycloak en docker compose

Servicio `keycloak` en el compose (modo `start-dev`, base de datos propia en el mismo
PostgreSQL o en `dev-file`) con `--import-realm` y un `realm-registro.json` versionado:
cliente público `registro-admin` con PKCE, rol de realm `admin` y un usuario de prueba
solo para desarrollo. Hecho cuando el endpoint de discovery del realm responde y el
usuario de prueba obtiene un token con el rol `admin`.

### §APP16 Imágenes Docker de API y frontend

`api/Dockerfile` multi-etapa (build con Maven, ejecución con JRE 21 y usuario no root) y
`web/Dockerfile` multi-etapa (build con Node, servido por nginx con fallback a
`index.html` y proxy de `/api` al servicio `api`). Ambos con `.dockerignore`. Hecho
cuando las dos imágenes se construyen limpias desde el compose.

### §APP17 Arranque completo con docker compose

Servicios `api` y `web` en el compose con `depends_on: condition: service_healthy` sobre
postgres y keycloak, healthcheck de la API vía actuator, `issuer-uri` coherente entre el
navegador y el contenedor de la API, y solo el puerto del frontend y el de Keycloak
publicados. README en español con requisitos, arranque, URLs y usuario de prueba. Hecho
cuando, desde un clon limpio, `docker compose up --build` permite registrarse y entrar
en administración.
