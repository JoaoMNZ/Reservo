package com.reservo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.jdbc.core.JdbcTemplate;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Testcontainers
@SpringBootTest
class ReservoApiApplicationTests {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Container
	@ServiceConnection
	static final PostgreSQLContainer db =
			new PostgreSQLContainer("postgres:17")
					.withDatabaseName("reservo_test")
					.withUsername("reservo")
					.withPassword("reservo");


	@Test
	void contextLoads() {

	}

	@Test
	void shouldConnectToPostgreSQLContainer() {
		String databaseName = jdbcTemplate.queryForObject("SELECT current_database()", String.class);
		assertEquals(db.getDatabaseName(), databaseName );
	}
}
