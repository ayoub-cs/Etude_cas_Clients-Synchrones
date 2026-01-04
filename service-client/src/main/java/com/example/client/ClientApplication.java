package com.example.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Point d'entrée principal de l'application cliente.
 * <p>
 * Cette application Spring Boot agit comme un client de microservices.
 * Elle utilise OpenFeign pour déclarer et consommer des API REST distantes
 * de manière déclarative et transparente, grâce à la découverte de services
 * (généralement via Eureka, Consul ou autre).
 * </p>
 * <p>
 * Annotations utilisées :
 * <ul>
 *   <li>{@link SpringBootApplication} : active l'auto-configuration Spring Boot,
 *       le scanning des composants et la création du contexte d'application.</li>
 *   <li>{@link EnableFeignClients} : active le scanning des interfaces annotées
 *       {@link org.springframework.cloud.openfeign.FeignClient} dans le package de base
 *       et ses sous-packages.</li>
 * </ul>
 * </p>
 * <p>
 * Une fois démarrée, l'application s'enregistre auprès du registre de services
 * (si configuré) et peut appeler les autres microservices via les clients Feign déclarés.
 * </p>
 */
@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.client")  // Optionnel mais explicite
public class ClientApplication {

    /**
     * Méthode main : point d'entrée de l'application Java.
     * <p>
     * Démarre le contexte Spring Boot et initialise tous les clients Feign déclarés.
     * </p>
     *
     * @param args arguments de la ligne de commande (peuvent être utilisés pour activer des profils Spring)
     */
    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);
    }
}