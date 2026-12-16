package com.example.product;
import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.*;
import org.springframework.context.annotation.*;
@Configuration
public class OpenApiConfig {
  @Bean OpenAPI api() {
    return new OpenAPI().info(new Info().title("Product API – Spring Boot").version("1.0"))
      .components(new Components().addSecuritySchemes("bearer", new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("bearer")))
      .addSecurityItem(new SecurityRequirement().addList("bearer"));
  }
}
