package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class GatewayserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayserviceApplication.class, args);
	}
	
//	@Bean
//	public RouteLocator configureRoute(RouteLocatorBuilder builder) {
//	       return builder.routes()
//	      .route("MICROSERVICE1", r->r.path("/app1/**").uri("lb://MICROSERVICE1")) //dynamic routing
//	      .route("MICROSERVICE2", r->r.path("/app2/**").uri("lb://MICROSERVICE2")) //dynamic routing
//	     // .route("APIGATEWAYAPP", r->r.path("/app3/**").uri("lb://APIGATEWAYAPP")) //dynamic routing
//	      .build();
//	}
//	@Bean
//	public RouteLocator configureRoute(RouteLocatorBuilder builder) {
//	    return builder.routes()
//	        .route("MICROSERVICE1", r -> r.path("/app1/**")
//	            .uri("lb://MICROSERVICE1")) // routes to MICROSERVICE1
//	        .route("MICROSERVICE2", r -> r.path("/app2/**")
//	            .uri("lb://MICROSERVICE2")) // routes to MICROSERVICE2
//	        // Uncomment if needed
//	        //.route("APIGATEWAYAPP", r -> r.path("/app3/**")
//	        //    .uri("lb://APIGATEWAYAPP")) 
//	        .build();
//	}

}
