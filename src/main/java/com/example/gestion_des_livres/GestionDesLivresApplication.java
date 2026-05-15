package com.example.gestion_des_livres;

import com.example.gestion_des_livres.Repository.LivreRepository;
import com.example.gestion_des_livres.model.Livre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestionDesLivresApplication{

    @Autowired
    LivreRepository livreRepository;
    public static void main(String[] args) {
        SpringApplication.run(GestionDesLivresApplication.class, args);
    }




}
