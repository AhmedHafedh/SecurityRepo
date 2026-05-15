package com.example.gestion_des_livres.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "livre")
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @ToString
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ISBN;
    @Column(nullable = false)
    private String auteur;
    private String Annee;
    private int nb_page;
    private double prix;
}
