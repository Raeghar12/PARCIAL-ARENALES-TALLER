package com.unu.operacion;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "MS Operaciones API",
        version = "1.0.0",
        description = "Microservicio de gestión de operaciones con MySQL"
    )
)
public class MsOperacionApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(MsOperacionApplication.class, args);
    }
}
