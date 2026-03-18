package com.example.demo.voiture;

import com.example.demo.location.Location;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoitureRepository extends JpaRepository<Voiture,Integer> {
}
