package com.mindtechapps.foodorderingsystem.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Food Ordering System API")
                        .version("1.0.0")
                        .description("""
                                REST API for a food ordering system for customers and management software for restaurants.
                                
                                The system allows:
                                - customers to register and login
                                - customers to browse and order food from a list of restaurants
                                - restaurants to manage their menus and orders.
                                """)
                        .contact(new Contact().name("József Martin Madai"))
                );
    }
}