package org.core.api;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;

@Slf4j
@SpringBootApplication
public class ApiApplication implements CommandLineRunner {

    private final Environment env;
	private final DataSource dataSource;

	public ApiApplication(Environment env, DataSource dataSource) {
		this.env = env;
		this.dataSource = dataSource;
	}

	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}

	@Override
	public void run(String @NonNull ... args) {
		log.info("====================================================================");
		log.info("API RESTFUL - Application started successfully!");

		// Real port (can be overridden via --server.port=... or application.properties)
		String port = env.getProperty("local.server.port");
		if (port == null) {
			port = env.getProperty("server.port", "8080");
		}
		String contextPath = env.getProperty("server.servlet.context-path", "");

		log.info("[-] Server running on port : {}", port);
		log.info("[-] Context path : {}", contextPath.isEmpty() ? "/" : contextPath);

		// Application BASE URL
		String baseUrl = "http://localhost:" + port + contextPath;
		log.info("[-] Base API URL : {}", baseUrl);

		// Swagger / OpenAPI (configs springdoc.*)
		String swaggerPath = env.getProperty("springdoc.swagger-ui.path", "/swagger-ui.html");
		String apiDocsPath = env.getProperty("springdoc.api-docs.path", "/v3/api-docs");

		log.info("[-] {} Swagger UI available in : {}{} {}", "\u001B[32m",baseUrl, swaggerPath, "\u001B[0m");
		log.info("[-] OpenAPI JSON in : {}{}", baseUrl, apiDocsPath);

		// Connection test (Database - Postgres)
		try (Connection connection = dataSource.getConnection()) {
			DatabaseMetaData metaData = connection.getMetaData();
			//logger.info("Conexão com o banco estabelecida com sucesso!");
			log.info("[-] Database : {}", metaData.getDatabaseProductName());
			log.info("[-] Database Version : {}", metaData.getDatabaseProductVersion());
			log.info("[-] Database User : {}", metaData.getUserName());
			log.info("[-] URL Connection : {}", metaData.getURL());
		} catch (Exception e) {
			log.error("!!! Failed to connect to the database. !!!", e);
			// NOTE: Here you can decide whether you want to stop the ApiApplication or continue.
			throw new RuntimeException("Database connection failed", e); // optional
		}

		log.info("[-] Active Profile : {}", (Object) env.getActiveProfiles());
		log.info("====================================================================");
	}
}