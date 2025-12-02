// Clase principal para arrancar la aplicación Spring Boot
package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.ComponentScan;

@org.springframework.boot.autoconfigure.SpringBootApplication
@ComponentScan({"org.example"}) // Escanea todo el paquete org.example
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args); // Arranca Spring Boot
    }
}
