package com.seplag.licitacao;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class LicitacaoApplication {

    public static void main(String[] args) {
        SpringApplication.run(LicitacaoApplication.class, args);
    }

    @GetMapping("/licitacao")
    public String licitacao() {
        return "Hello Licitacao!";
    }
}
