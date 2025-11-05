package com.collins.Card.Mircoservice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
        info = @Info(
                title = "Card Microservice REST API Documentation",
                description = "Card REST API Documentation",
                version = "v1",
                contact = @Contact(
                        name = "Collins Daberechukwu",
                        email = "collinsdaberechi20@gmail.com",
                        url = "www.209Card.com"
                )
        )
)
public class SwaggerConfig {
}
