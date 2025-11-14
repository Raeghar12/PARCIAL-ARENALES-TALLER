package com.unu.producto;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "MS Productos API",
        version = "1.0.0",
        description = "Microservicio de gestión de productos con PostgreSQL"
    )
)
public class MsProductoApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(MsProductoApplication.class, args);
    }
}
