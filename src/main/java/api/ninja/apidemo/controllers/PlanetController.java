package api.ninja.apidemo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import api.ninja.apidemo.models.Planet;
import api.ninja.apidemo.services.PlanetService;

@Controller
@RequestMapping(path = "/planets")
public class PlanetController {
    
    @Autowired
    private PlanetService planetSvc;

    @GetMapping
    public String getPlanets(@RequestParam("planet") String planet, Model model) {
        model.addAttribute("planet", planet);
        List<Planet> planets = planetSvc.getPlanets(planet);
        model.addAttribute("planets", planets);
        return "planets";
    }

    @PostMapping(path = "/specification")
    public String getPlanetsBySpecification(@RequestBody MultiValueMap<String, String> form, Model model) {
        String min_mass = form.getFirst("min_mass");
        String max_mass = form.getFirst("max_mass");
        String min_distance_light_year = form.getFirst("min_distance_light_year");
        String max_distance_light_year = form.getFirst("max_distance_light_year");
        System.out.println("min_mass: " + min_mass + " max_mass: " + max_mass + " min_distance_light_year: " + min_distance_light_year + " max_distance_light_year: " + max_distance_light_year);
        List<Planet> planets = planetSvc.getPlanetsBySpecification(min_mass, max_mass, min_distance_light_year, max_distance_light_year);
        System.out.println("Data passed correctly");
        model.addAttribute("planets", planets);
        return "planets";
    }
}
