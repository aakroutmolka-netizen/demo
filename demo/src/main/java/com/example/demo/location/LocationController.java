package com.example.demo.location;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@AllArgsConstructor

@RestController
public class LocationController {
    private final  LocationRepository repository;
    @PostMapping("/location/create")
    public Location addLocation(@RequestBody Location location){
        return repository.save(location);
    }

}
