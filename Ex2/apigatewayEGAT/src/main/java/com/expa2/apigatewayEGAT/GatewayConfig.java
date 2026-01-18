package com.expa2.apigatewayEGAT;

import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.path;

@Configuration
public class GatewayConfig {

    @Bean
    public RouterFunction<ServerResponse> bibliotecasRoute() {
        return route("bibliotecas-service")
                .GET("/api/revistas/**", request ->
                        ServerResponse.status(302)
                                .location(java.net.URI.create("http://localhost:8081" + request.uri().getPath()))
                                .build())
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> escuelasRoute() {
        return route("escuelas-service")
                .GET("/api/niños/**", request ->
                        ServerResponse.status(302)
                                .location(java.net.URI.create("http://localhost:8082" + request.uri().getPath()))
                                .build())
                .build();
    }
}