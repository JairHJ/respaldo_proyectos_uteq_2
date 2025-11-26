package com.example.api_gateway.config;

import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;
import org.springframework.web.servlet.function.HandlerFilterFunction;
import org.springframework.web.servlet.function.ServerRequest;

import static org.springframework.cloud.gateway.server.mvc.filter.FilterFunctions.stripPrefix;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.web.servlet.function.RequestPredicates.path;

@Configuration
public class GatewayConfig {

        // Filtro que captura los 4xx/5xx del backend (lanzados como excepciones) y
        // devuelve el mismo status al cliente en lugar de 500.
                private static final HandlerFilterFunction<ServerResponse, ServerResponse> propagateBackendStatus =
                                (ServerRequest request, org.springframework.web.servlet.function.HandlerFunction<ServerResponse> next) -> {
                                        try {
                                                return next.handle(request);
                                        } catch (HttpStatusCodeException ex) {
                                                return ServerResponse.status(ex.getStatusCode())
                                                                .body(ex.getResponseBodyAsString());
                                        }
                                };

    @Bean
    public RouterFunction<ServerResponse> gatewayRoutes() {
        return route("msa")
                .route(path("/msa/**"), request -> HandlerFunctions.http("lb://msa").handle(request))
                .filter(stripPrefix(1))
                .filter(propagateBackendStatus)
                .build()
                .and(route("msb")
                        .route(path("/msb/**"), request -> HandlerFunctions.http("lb://msb").handle(request))
                        .filter(stripPrefix(1))
                        .filter(propagateBackendStatus)
                        .build());
    }
}
