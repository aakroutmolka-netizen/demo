package com.example.demo.voiture;

import com.example.demo.location.Location;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor

@RestController
public class VoitureController {
    private final VoitureRepository voitureRepository;
    @PostMapping("/voiture/create")
    public Voiture addVoiture(@RequestBody Voiture voiture){
            return voitureRepository.save(voiture);
    }
    @GetMapping("/voiture/getall")
    public List<Voiture> getAllVoiture(){
        return voitureRepository.findAll();
    }
    @GetMapping("/voiture/getById/{id}")
    public Voiture getById(@PathVariable("id") Integer id){
        return voitureRepository.findById(id).orElse(new Voiture());

    }
    @PutMapping("voiture/update/{id}")
    public Voiture updateVoiture(@PathVariable Integer id, @RequestBody Voiture voitureDetails) {
            if (voitureDetails != null && voitureRepository.existsById(id)) {
                voitureDetails.setId(id);
                return voitureRepository.save(voitureDetails);
            }
            return null;
    }

    @DeleteMapping("voiture/delete/{id}")
    public void deleteVoiture(@PathVariable Integer id) {
        voitureRepository.deleteById(id);
    }

}




