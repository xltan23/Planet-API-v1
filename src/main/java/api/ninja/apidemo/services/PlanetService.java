package api.ninja.apidemo.services;

import java.io.Reader;
import java.io.StringReader;
import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import api.ninja.apidemo.models.Planet;
import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;

@Service
public class PlanetService {
    
    public static final String URL =  "https://api.api-ninjas.com/v1/planets";

    @Value("${API_NINJAS_API_KEY}")
    private String apiKey;

    public List<Planet> getPlanets(String planet) {

        String payload = "";

        try {
            String url = UriComponentsBuilder.fromUriString(URL)
                .queryParam("name",planet)
                .toUriString();

            RequestEntity<Void> req = RequestEntity.get(url)
                .header("X-Api-Key", apiKey)
                .build();
            RestTemplate template = new RestTemplate();
            ResponseEntity<String> resp = template.exchange(req, String.class);
            payload = resp.getBody();
            System.out.println("Payload: " + payload);
        } catch (Exception e) {
            payload = "Planet not found";
            System.err.println("Error: " + e.getMessage());
        }
        Reader reader = new StringReader(payload);
        JsonReader jr = Json.createReader(reader);
        JsonArray ja = jr.readArray();
        List<Planet> planets = new LinkedList<>();
        for (int i = 0; i < ja.size(); i++) {
            JsonObject jo = ja.getJsonObject(i);
            planets.add(Planet.create(jo));
        }
        return planets;
    }

    public List<Planet> getPlanetsBySpecification(String min_mass, String max_mass, String min_distance_light_year, String max_distance_light_year) {
        
        String payload = "";

        try {
            String url = UriComponentsBuilder.fromUriString(URL)
                .queryParam("min_mass",min_mass)
                .queryParam("max_mass",max_mass)
                .queryParam("min_distance_light_year",min_distance_light_year)
                .queryParam("max_distance_light_year",max_distance_light_year)
                .toUriString();

            RequestEntity<Void> req = RequestEntity.get(url)
                .header("X-Api-Key", apiKey)
                .build();
            RestTemplate template = new RestTemplate();
            ResponseEntity<String> resp = template.exchange(req, String.class);
            payload = resp.getBody();
            System.out.println("Payload: " + payload);
        } catch (Exception e) {
            payload = "Planet not found";
            System.err.println("Error: " + e.getMessage());
        }
        Reader reader = new StringReader(payload);
        JsonReader jr = Json.createReader(reader);
        JsonArray ja = jr.readArray();
        List<Planet> planets = new LinkedList<>();
        for (int i = 0; i < ja.size(); i++) {
            JsonObject jo = ja.getJsonObject(i);
            planets.add(Planet.create(jo));
        }
        return planets;
    }
}
