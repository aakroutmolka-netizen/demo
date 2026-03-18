package com.example.demo.location;

import com.example.demo.client.Client;
import com.example.demo.voiture.Voiture;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.*;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class Location {
    @Id
    @GeneratedValue
    private Long id;
    private String marque;
    private String modele;
    private double prixParJour;
    private boolean disponible;
    @ManyToOne
    @JoinColumn(name = "voiture_id")
    private Voiture voiture;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    private LocalDate dateDebut;
    private LocalDate dateFin;
}
