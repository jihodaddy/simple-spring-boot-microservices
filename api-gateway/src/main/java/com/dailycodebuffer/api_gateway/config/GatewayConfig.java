package com.dailycodebuffer.api_gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {
/*
 * 코드에 동적으로 생성하는 방식s
 */
//    @Bean
//    public RouteLocator customRouterLocator(RouteLocatorBuilder builder) {
//        return builder.routes()
//                .route("employee-service", r -> r
//                                .path("/employee/**")
//                                .uri("lb://EMPLOYEE-SERVICE")
//                        )
//                .route("department-service", r -> r
//                        .path("/department/**")
//                        .uri("lb://DEPARTMENT-SERVICE")
//                )
//                .build();
//    }
}
