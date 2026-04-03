package com.seplag.planejamento;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class PlanejamentoApplication {

    public static void main(String[] args) {
        SpringApplication.run(PlanejamentoApplication.class, args);
    }

    @GetMapping("/planejamento")
    public String planejamento() {
        return "Hello Planejamento!";
    }
}
