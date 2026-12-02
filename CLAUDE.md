# Proyecto_2

> Guía para Claude Code. Mantén este fichero breve y actualizado: se carga en cada sesión.

## Descripción
<!-- Qué hace el proyecto y para quién, en 2-3 líneas. -->

## Stack
<!-- Lenguajes, frameworks, base de datos (p. ej. PostgreSQL en Docker), etc. -->

## Estructura
<!-- Carpetas principales y qué contiene cada una. -->

## Comandos
<!-- Rellenar cuando existan. -->
- Instalar dependencias: `...`
- Base de datos local: `cp .env.example .env` (primera vez) y `docker compose up -d postgres`
  (PostgreSQL 16 con healthcheck; datos en el volumen `pgdata`)
- Arrancar en local: `...`
- Tests: `...`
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
