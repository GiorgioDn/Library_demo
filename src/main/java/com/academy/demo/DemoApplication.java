package com.academy.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import io.github.cdimascio.dotenv.Dotenv;

/**
 * Main Spring Boot application class.
 * This class serves as the entry point for the Spring Boot application.
 * It configures environment variables from .env file and sets up CORS (Cross-Origin Resource Sharing)
 * to allow local development with frontend applications running on different ports.
 */
@SpringBootApplication
public class DemoApplication {

	/**
	 * Main entry point of the application.
	 * Loads environment variables from .env file (if present) and makes them available
	 * to Spring so they can be referenced via ${ENV_VAR} in application.yaml.
	 * 
	 * @param args Command-line arguments passed to the application.
	 */
	public static void main(String[] args) {
		// Load .env file (if present) and copy variables to system properties so
		// Spring can reference them via ${ENV_VAR} in application.yaml
		Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
		dotenv.entries().forEach(entry -> {
			String key = entry.getKey();
			String value = entry.getValue();
			if (System.getProperty(key) == null && System.getenv(key) == null) {
				System.setProperty(key, value);
			}
		});

		SpringApplication.run(DemoApplication.class, args);
	}

	/**
	 * Configures CORS (Cross-Origin Resource Sharing) for the application.
	 * Allows requests from localhost on any port, enabling local frontend development.
	 * Permits GET, POST, PUT, DELETE, and OPTIONS HTTP methods with credentials.
	 * 
	 * @return A WebMvcConfigurer with CORS settings.
	 */
	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**")
						.allowedOriginPatterns("http://localhost:*")
						.allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
						.allowCredentials(true);
			}
		};
	}
}
