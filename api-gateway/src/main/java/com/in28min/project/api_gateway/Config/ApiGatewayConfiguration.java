package com.in28min.project.api_gateway.Config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiGatewayConfiguration {

    @Bean
    public RouteLocator getRouter(RouteLocatorBuilder builder){
        return builder.routes()
                .route(p->p.path("/orders/**")
                        .uri("lb://ORDER"))
                .route(p->p.path("/payment/**")
                        .uri("lb://PAYMENT"))
                .build();

    }
}
