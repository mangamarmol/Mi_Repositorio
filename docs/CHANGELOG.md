# Shipped Ledger

## Block A — Backend

- ✅ **APP2** **No existe la aplicación Spring Boot que sirva la API de registro** — La API Spring Boot 3.5 arranca contra el PostgreSQL del compose y responde UP en /actuator/health.
  checked **La API arranca contra el postgres del compose y su health check responde UP** mvnw spring-boot:run con .env cargado responde status UP en /actuator/health y mvnw package pasa los tests.

## Block B — Frontend

## Block C — Entorno y entrega

- ✅ **APP1** **No hay base de datos PostgreSQL local contra la que desarrollar la API** — PostgreSQL 16 local arranca con docker compose, configurado por .env, y queda healthy y accesible con psql.
  checked **PostgreSQL local healthy y accesible con psql** docker compose up -d postgres deja el contenedor healthy y psql ejecuta select 1 dentro de él
