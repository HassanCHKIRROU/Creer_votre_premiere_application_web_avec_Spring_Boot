package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * Classe principale de l'application SafetyNet Alerts.
 * Cette classe démarre l'application Spring Boot. 
 * Elle est annotée avec {@link SpringBootApplication},
 */

@SpringBootApplication
public class SafetyApplication {
	
	/*
     * Point d'entrée principal de l'application.
     */

	public static void main(String[] args) {
		SpringApplication.run(SafetyApplication.class, args);
	}

}
