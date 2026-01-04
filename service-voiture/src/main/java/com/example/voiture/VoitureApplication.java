package com.example.voiture;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée principal du microservice de gestion des voitures.
 * <p>
 * Ce service expose une API REST permettant de récupérer les informations
 * d'une voiture associée à un client. Il est conçu pour être intégré dans
 * une architecture de microservices basée sur Spring Cloud, avec découverte
 * de services via Eureka (ou autre registre) et consommation par d'autres
 * services (ex. via Feign, RestTemplate ou WebClient).
 * </p>
 * <p>
 * L'annotation {@link SpringBootApplication} active :
 * <ul>
 *   <li>L'auto-configuration Spring Boot</li>
 *   <li>Le scanning des composants (@Component, @Service, @Repository, @Controller...)</li>
 *   <li>La création du contexte d'application</li>
 * </ul>
 * </p>
 * <p>
 * Une fois démarré, le service est accessible sur le port configuré
 * (par défaut 8080, souvent modifié à 8081 pour ce service) et s'enregistre
 * auprès du serveur Eureka sous le nom <strong>service-voiture</strong>.
 * </p>
 */
@SpringBootApplication
public class VoitureApplication {

    /**
     * Méthode main : point d'entrée de l'application Java.
     * <p>
     * Démarre le contexte Spring Boot et lance le serveur embarqué (Tomcat par défaut).
     * </p>
     *
     * @param args arguments de la ligne de commande (utilisables pour activer des profils Spring, ex. --spring.profiles.active=dev)
     */
    public static void main(String[] args) {
        SpringApplication.run(VoitureApplication.class, args);
    }
}