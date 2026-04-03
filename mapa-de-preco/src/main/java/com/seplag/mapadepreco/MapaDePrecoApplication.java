package com.seplag.mapadepreco;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class MapaDePrecoApplication {

    public static void main(String[] args) {
        SpringApplication.run(MapaDePrecoApplication.class, args);
    }

    @GetMapping("/mapa-de-preco")
    public String mapaDePreco() {
        return "Hello Mapa de Preco!";
    }
}
