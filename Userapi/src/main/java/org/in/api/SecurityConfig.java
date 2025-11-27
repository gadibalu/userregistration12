package org.in.api;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class SecurityConfig {
	@Bean
	public RouteLocator customrouteLocator(RouteLocatorBuilder builder) {
		
	return	builder.routes().route("userregistration",r->r.path("/create")
				.and().method("post").uri("http://host.docker.internal:9090"))
		.route("userupdate",r->r.path("/update{uid}")
				.and().method("update").uri("http://host.docker.internal:9091"))
		.route("userget",r->r.path("/get{uid}")
				.and().method("get").uri("http://host.docker.internal:9092"))
		.build();
		
		
		
	}

}
