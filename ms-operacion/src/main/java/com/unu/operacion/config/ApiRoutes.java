package com.unu.operacion.config;

public class ApiRoutes {
    
    public static final String BASE_PATH = "/api/operaciones";
    public static final String REGISTRAR = "/registrar";
    public static final String LISTAR = "/listar";
    public static final String POR_CLIENTE = "/cliente/{idCliente}";
    
    private ApiRoutes() {
        // Clase utilitaria, no debe ser instanciada
    }
}
