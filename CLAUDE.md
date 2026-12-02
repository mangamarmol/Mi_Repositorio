# Proyecto_2

> Guía para Claude Code. Mantén este fichero breve y actualizado: se carga en cada sesión.

## Descripción
<!-- Qué hace el proyecto y para quién, en 2-3 líneas. -->

## Stack
- API: Java 21, Spring Boot 3.5 (web, validation, data-jpa, Flyway, actuator), Maven Wrapper.
- Base de datos: PostgreSQL 16 en docker compose.

## Estructura
- `api/`: API Spring Boot (paquete `com.proyecto2.api`).
- `docs/`: roadmap, changelog y diseño, gobernados por roadkeep (no editar a mano).
- `docker-compose.yml`, `.env.example`: entorno local.

## Comandos
<!-- Rellenar cuando existan. -->
- Instalar dependencias: `...`
- Base de datos local: `cp .env.example .env` (primera vez) y `docker compose up -d postgres`
  (PostgreSQL 16 con healthcheck; datos en el volumen `pgdata`)
- Cargar variables (bash, desde la raíz): `set -a; . ./.env; set +a`. Spring no lee `.env` por sí solo.
- Arrancar la API: `cd api && ./mvnw spring-boot:run` → `http://localhost:8080/actuator/health`
- Tests y build: `cd api && ./mvnw package` (los tests necesitan el postgres del compose levantado)
- Lint / formato: `...`

## Docker
- Este equipo usa Docker a través de FreeHarbor: usar `freeharbor read ...` para diagnóstico
  (ps, logs, health, ports) antes que el CLI `docker`.
- Las acciones que modifican (`freeharbor do ...`) requieren confirmación.

## Convenciones
- Idioma de la documentación y comentarios: español.
<!-- Estilo de código, nombres, ramas, formato de commits... -->

## Notas importantes
<!-- Cosas no obvias: dependencias externas, credenciales (nunca en el repo), limitaciones. -->
