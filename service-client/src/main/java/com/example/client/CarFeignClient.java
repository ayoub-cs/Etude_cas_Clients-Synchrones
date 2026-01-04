package com.example.client;

import com.example.dto.CarResponse;  // À adapter selon ton DTO
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Client Feign déclaratif pour interagir avec le service de gestion des voitures.
 * <p>
 * Ce client permet de récupérer les informations d'une voiture associée à un client spécifique.
 * Il utilise la découverte de service (Eureka ou similaire) via le nom "service-voiture".
 * En cas d'erreur, un fallback peut être configuré (via @FeignClient(fallback = ...)).
 * </p>
 * <p>
 * Bonnes pratiques appliquées :
 * <ul>
 *   <li>Typage fort du retour (ResponseEntity&lt;CarResponse&gt; au lieu d'Object).</li>
 *   <li>Utilisation de ResponseEntity pour gérer les codes HTTP et erreurs.</li>
 *   <li>Documentation des paramètres et retours.</li>
 *   <li>Configuration optionnelle pour fallback et primary=false si nécessaire.</li>
 * </ul>
 * </p>
 */
@FeignClient(
        name = "service-voiture",
        primary = false  // Optionnel : désactive @Primary si plusieurs clients Feign existent
        // fallback = CarFeignClientFallback.class  // À activer pour un circuit breaker (ex. avec Resilience4j)
)
public interface CarFeignClient {

    /**
     * Récupère les détails d'une voiture associée à un client donné.
     * <p>
     * Endpoint cible : GET /api/cars/byClient/{clientId}
     * </p>
     *
     * @param clientId l'identifiant unique du client (doit être positif)
     * @return ResponseEntity contenant les données de la voiture (ou 404 si non trouvée)
     */
    @GetMapping("/api/cars/byClient/{clientId}")
    ResponseEntity<CarResponse> getCarByClientId(@PathVariable("clientId") Long clientId);
}