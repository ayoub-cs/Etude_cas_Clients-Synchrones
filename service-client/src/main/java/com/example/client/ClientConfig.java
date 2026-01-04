package com.example.client;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuration des clients HTTP avec load balancing pour les appels inter-services.
 * <p>
 * Cette classe fournit des beans préconfigurés pour :
 * <ul>
 *   <li>{@link RestTemplate} : client HTTP synchrone et bloquant (legacy mais encore utilisé).</li>
 *   <li>{@link WebClient.Builder} : client HTTP réactif, non-bloquant et moderne (recommandé pour les nouvelles applications).</li>
 * </ul>
 * </p>
 * <p>
 * L'annotation {@link LoadBalanced} (fournie par Spring Cloud LoadBalancer) permet
 * d'activer le load balancing côté client lors de l'utilisation de noms de services
 * (ex. "http://service-voiture/api/...") au lieu d'URL fixes. Le résolveur s'appuie
 * sur le registre de découverte (Eureka, Consul, etc.).
 * </p>
 */
@Configuration
public class ClientConfig {

    /**
     * Bean RestTemplate avec load balancing activé.
     * <p>
     * À utiliser pour les appels HTTP synchrones classiques.
     * Note : RestTemplate est en mode maintenance depuis Spring 5.
     * Préférer WebClient pour les nouveaux développements.
     * </p>
     *
     * @return une instance configurée de RestTemplate
     */
    @Bean
    @LoadBalanced
    public RestTemplate loadBalancedRestTemplate() {
        return new RestTemplate();
    }

    /**
     * Bean WebClient.Builder avec load balancing activé.
     * <p>
     * Recommandé pour les applications modernes (réactives ou non).
     * L'utilisation se fait via :
     * <pre>
     * @Autowired
     * private WebClient.Builder webClientBuilder;
     *
     * webClientBuilder.build().get()
     *     .uri("http://service-voiture/api/cars/{id}", id)
     *     .retrieve()
     *     .bodyToMono(CarResponse.class);
     * </pre>
     * </p>
     *
     * @return un builder WebClient prêt pour le load balancing
     */
    @Bean
    @LoadBalanced
    public WebClient.Builder loadBalancedWebClientBuilder() {
        return WebClient.builder();
    }
}