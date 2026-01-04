package com.example.client;

import com.example.dto.CarResponse;  // À adapter selon ton DTO réel
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

/**
 * Contrôleur REST exposant des endpoints pour récupérer les informations
 * d'une voiture associée à un client, en démontrant trois approches différentes :
 * <ul>
 *   <li>RestTemplate (synchrone, legacy)</li>
 *   <li>OpenFeign (déclaratif avec load balancing)</li>
 *   <li>WebClient (réactif, moderne et recommandé)</li>
 * </ul>
 */
@RestController
@RequiredArgsConstructor
@Slf4j
public class ClientController {

    private final RestTemplate loadBalancedRestTemplate;
    private final CarFeignClient carFeignClient;
    private final WebClient.Builder loadBalancedWebClientBuilder;

    private static final String CAR_SERVICE_NAME = "service-voiture";

    /**
     * Récupère la voiture d'un client via RestTemplate (approche synchrone classique).
     * <p>
     * Utilise le load balancing grâce au bean @LoadBalanced.
     * </p>
     */
    @GetMapping("/api/clients/{id}/car/rest")
    public ResponseEntity<CarResponse> getCarWithRestTemplate(@PathVariable("id") Long clientId) {
        log.info("Appel RestTemplate vers {} pour le client ID: {}", CAR_SERVICE_NAME, clientId);

        CarResponse car = loadBalancedRestTemplate.getForObject(
                "http://" + CAR_SERVICE_NAME + "/api/cars/byClient/{clientId}",
                CarResponse.class,
                clientId
        );

        return ResponseEntity.ok(car);
    }

    /**
     * Récupère la voiture d'un client via OpenFeign (approche déclarative).
     * <p>
     * Le load balancing et la découverte de service sont gérés automatiquement.
     * </p>
     */
    @GetMapping("/api/clients/{id}/car/feign")
    public ResponseEntity<CarResponse> getCarWithFeign(@PathVariable("id") Long clientId) {
        log.info("Appel Feign vers {} pour le client ID: {}", CAR_SERVICE_NAME, clientId);

        ResponseEntity<CarResponse> response = carFeignClient.getCarByClientId(clientId);

        return ResponseEntity.status(response.getStatusCode()).body(response.getBody());
    }

    /**
     * Récupère la voiture d'un client via WebClient (approche réactive moderne).
     * <p>
     * Version synchrone avec .block() pour compatibilité REST classique.
     * Préférer une version pleinement réactive avec Mono<ResponseEntity<>> en production avancée.
     * </p>
     */
    @GetMapping("/api/clients/{id}/car/webclient")
    public ResponseEntity<CarResponse> getCarWithWebClient(@PathVariable("id") Long clientId) {
        log.info("Appel WebClient vers {} pour le client ID: {}", CAR_SERVICE_NAME, clientId);

        CarResponse car = loadBalancedWebClientBuilder.build()
                .get()
                .uri("http://" + CAR_SERVICE_NAME + "/api/cars/byClient/{clientId}", clientId)
                .retrieve()
                .onStatus(status -> status.value() >= 400, clientResponse ->
                        clientResponse.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Erreur du service voiture : " + body)))
                .bodyToMono(CarResponse.class)
                .block();  // Blocage synchrone (acceptable dans un contrôleur @RestController classique)

        return ResponseEntity.ok(car);
    }

    // Version alternative pleinement réactive (à utiliser si le contrôleur devient @RestController avec Mono)
    /*
    @GetMapping("/api/clients/{id}/car/webclient-reactive")
    public Mono<ResponseEntity<CarResponse>> getCarReactive(@PathVariable("id") Long clientId) {
        return loadBalancedWebClientBuilder.build()
                .get()
                .uri("http://" + CAR_SERVICE_NAME + "/api/cars/byClient/{clientId}", clientId)
                .retrieve()
                .toEntity(CarResponse.class);
    }
    */
}