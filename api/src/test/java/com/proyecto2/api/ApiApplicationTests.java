package com.proyecto2.api;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * Arranca la aplicación completa contra el PostgreSQL del docker compose
 * (requiere `docker compose up -d postgres` y las variables de .env cargadas).
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApiApplicationTests {

	@Autowired
	private TestRestTemplate rest;

	@Test
	void elHealthCheckRespondeUp() {
		ResponseEntity<String> respuesta = rest.getForEntity("/actuator/health", String.class);

		assertThat(respuesta.getStatusCode()).isEqualTo(HttpStatus.OK);
		assertThat(respuesta.getBody()).contains("\"status\":\"UP\"");
	}

}
