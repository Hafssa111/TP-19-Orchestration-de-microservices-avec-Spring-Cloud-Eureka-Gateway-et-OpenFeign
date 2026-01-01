package com.example.gateway.config;

import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("service-client", r -> r.path("/api/clients/**")
                        .uri("lb://SERVICE-CLIENT"))
                .route("service-client-single", r -> r.path("/api/client/**")
                        .uri("lb://SERVICE-CLIENT"))
                .route("service-voiture", r -> r.path("/api/voitures/**")
                        .uri("lb://SERVICE-VOITURE"))
                .build();
    }

    @Bean
    public DiscoveryClientRouteDefinitionLocator discoveryClientRouteLocator(
            ReactiveDiscoveryClient reactiveDiscoveryClient,
            DiscoveryLocatorProperties discoveryLocatorProperties) {
        return new DiscoveryClientRouteDefinitionLocator(reactiveDiscoveryClient, discoveryLocatorProperties);
    }
}
