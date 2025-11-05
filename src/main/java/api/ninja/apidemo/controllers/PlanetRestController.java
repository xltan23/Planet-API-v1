package api.ninja.apidemo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import api.ninja.apidemo.models.Planet;
import api.ninja.apidemo.services.PlanetService;
import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;

@RestController
@RequestMapping(path = "/restplanets")
public class PlanetRestController {

    @Autowired
    private PlanetService planetSvc;

    @GetMapping(value="{planet}")
    public ResponseEntity<String> getPlanets(@PathVariable("planet") String planet) {
        List<Planet> planets = planetSvc.getPlanets(planet);
        JsonArrayBuilder jab = Json.createArrayBuilder();
        for (Planet p : planets) {
            System.out.println(p.getName());
            jab.add(p.toJsonObject());
        }
        if (planets.isEmpty()) {
            return ResponseEntity.ok().body("Planet not found");
        }
        return ResponseEntity.ok().body("Planets" + jab.build().toString());
    }
    

}
