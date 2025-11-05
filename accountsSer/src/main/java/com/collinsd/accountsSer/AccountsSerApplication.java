package com.collinsd.accountsSer;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl" )
@OpenAPIDefinition(
		 info = @Info(
				title = "Accounts microservice REST API Documentation",
				description = "209Bank microservice REST API Documentation",
				version = " v1",
				contact = @Contact(
						name = "Collins Romeo",
						email = "collinsdaberechi20@gmail.com",
						url = "Collins personal site"
				)
		)
)
public class AccountsSerApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsSerApplication.class, args);
	}

}
