package com.example.voiture;

import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur REST du microservice de gestion des voitures.
 * <p>
 * Expose un endpoint pour récupérer les informations d'une voiture associée à un client donné.
 * Ce service est destiné à être consommé par d'autres microservices (ex. via Feign, RestTemplate ou WebClient)
 * dans une architecture basée sur Spring Cloud avec découverte de services (Eureka).
 * </p>
 */
@RestController
@RequestMapping("/api/cars")
@Slf4j
@RequiredArgsConstructor
public class CarController {

    /**
     * Récupère les détails de la voiture associée à un client.
     * <p>
     * Simulation d'un léger délai réseau/base de données (50 ms).
     * En production, cet appel interrogerait un repository ou un autre service.
     * </p>
     *
     * @param clientId l'identifiant du client propriétaire de la voiture
     * @return ResponseEntity contenant les données de la voiture avec statut HTTP 200
     */
    @GetMapping("/byClient/{clientId}")
    public ResponseEntity<CarResponse> getCarByClientId(@PathVariable("clientId") Long clientId) {
        log.info("Requête reçue : recherche de la voiture pour le client ID {}", clientId);

        // Simulation d'un traitement ou appel base de données
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.warn("Thread interrompu pendant le traitement de la requête pour client ID {}", clientId);
        }

        CarResponse car = CarResponse.builder()
                .id(10L)
                .marque("Toyota")
                .modele("Yaris")
                .clientId(clientId)
                .build();

        log.info("Voiture retournée avec succès pour le client ID {}", clientId);
        return ResponseEntity.ok(car);
    }

    /**
     * DTO de réponse pour les informations de voiture.
     * <p>
     * Utilisation d'un DTO dédié plutôt qu'une entité domaine permet de :
     * <ul>
     *   <li>Contrôler précisément les données exposées via l'API</li>
     *   <li>Éviter les problèmes de sérialisation Jackson (cycles, lazy loading)</li>
     *   <li>Faciliter l'évolution de l'API sans impacter le modèle interne</li>
     * </ul>
     * </p>
     */
    @Getter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @ToString
    public static class CarResponse {
        private Long id;
        private String marque;
        private String modele;
        private Long clientId;
    }
}