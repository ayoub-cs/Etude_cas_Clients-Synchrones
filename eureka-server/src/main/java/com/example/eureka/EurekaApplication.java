package com.example.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Point d'entrée principal du serveur Eureka (Service Registry & Discovery).
 * <p>
 * Ce microservice agit comme un registre centralisé permettant aux autres services
 * de s'enregistrer (register) et de se découvrir mutuellement (discovery) de manière dynamique.
 * Il est essentiel dans une architecture de microservices basée sur Spring Cloud Netflix.
 * </p>
 * <p>
 * Annotations utilisées :
 * <ul>
 *   <li>{@link SpringBootApplication} : active l'auto-configuration, le component scanning
 *       et la création du contexte Spring Boot</li>
 *   <li>{@link EnableEurekaServer} : transforme cette application en serveur Eureka</li>
 * </ul>
 * </p>
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaApplication {

	/**
	 * Méthode main : point d'entrée de l'application Java.
	 * <p>
	 * Démarre le contexte Spring Boot et lance le serveur Eureka.
	 * Une fois démarré, l'interface web d'Eureka est accessible à l'adresse :
	 * <strong>http://localhost:8761</strong> (port par défaut).
	 * </p>
	 *
	 * @param args arguments de la ligne de commande (non utilisés ici, mais transmissibles pour des profils Spring)
	 */
	public static void main(String[] args) {
		SpringApplication.run(EurekaApplication.class, args);
	}
}