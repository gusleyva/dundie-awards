package com.ninjaone.dundie_awards.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI dundieAwardsOpenAPI() {
        Server localServer = new Server();
        localServer.setUrl("http://localhost:3000");
        localServer.setDescription("Local Development Server");

        Contact contact = new Contact();
        contact.setName("NinjaOne");
        contact.setEmail("contact@ninjaone.com");

        Info info = new Info()
                .title("Dundie Awards API")
                .version("1.0.0")
                .description("API for managing employees and Dundie awards in the organization")
                .contact(contact)
                .license(new License()
                        .name("Apache 2.0")
                        .url("https://www.apache.org/licenses/LICENSE-2.0.html"));

        return new OpenAPI()
                .info(info)
                .servers(List.of(localServer));
    }
}
