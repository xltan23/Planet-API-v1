package api.ninja.apidemo.models;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import jakarta.json.JsonValue;

public class Planet {
    
    private String name;
    private Double mass;
    private Double radius;
    private Double period;
    private Double semi_major_axis;
    private Double temperature;
    private Double distance_light_year;
    private Double host_star_mass;
    private Double host_star_temperature;

    public Planet() {
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Double getMass() {
        return mass;
    }
    public void setMass(Double mass) {
        this.mass = mass;
    }
    public Double getRadius() {
        return radius;
    }
    public void setRadius(Double radius) {
        this.radius = radius;
    }
    public Double getPeriod() {
        return period;
    }
    public void setPeriod(Double period) {
        this.period = period;
    }
    public Double getSemi_major_axis() {
        return semi_major_axis;
    }
    public void setSemi_major_axis(Double semi_major_axis) {
        this.semi_major_axis = semi_major_axis;
    }
    public Double getTemperature() {
        return temperature;
    }
    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }
    public Double getDistance_light_year() {
        return distance_light_year;
    }
    public void setDistance_light_year(Double distance_light_year) {
        this.distance_light_year = distance_light_year;
    }
    public Double getHost_star_mass() {
        return host_star_mass;
    }
    public void setHost_star_mass(Double host_star_mass) {
        this.host_star_mass = host_star_mass;
    }
    public Double getHost_star_temperature() {
        return host_star_temperature;
    }
    public void setHost_star_temperature(Double host_star_temperature) {
        this.host_star_temperature = host_star_temperature;
    }

    public static Planet create(JsonObject jo) {
        Planet p = new Planet();
        p.setName(jo.getString("name"));
        p.setMass(jo.getJsonNumber("mass").doubleValue());
        p.setRadius(null);
        JsonValue radiusValue = jo.get("radius");
        if (radiusValue != null && radiusValue != JsonValue.NULL) {
            p.setRadius(jo.getJsonNumber("radius").doubleValue());
        }
        p.setPeriod(jo.getJsonNumber("period").doubleValue());
        p.setSemi_major_axis(null);
        JsonValue smaValue = jo.get("semi_major_axis");
        if (smaValue != null && smaValue != JsonValue.NULL) {
            p.setSemi_major_axis(jo.getJsonNumber("semi_major_axis").doubleValue());
        }
        p.setTemperature(null);
        JsonValue tempValue = jo.get("temperature");
        if (tempValue != null && tempValue != JsonValue.NULL) {
            p.setTemperature(jo.getJsonNumber("temperature").doubleValue());
        }
        p.setDistance_light_year(jo.getJsonNumber("distance_light_year").doubleValue());
        p.setHost_star_mass(jo.getJsonNumber("host_star_mass").doubleValue());
        p.setHost_star_temperature(jo.getJsonNumber("host_star_temperature").doubleValue());
        return p;
    }

    public JsonObject toJsonObject() {
        JsonObjectBuilder job = Json.createObjectBuilder();
        job.add("name", this.name)
            .add("mass", this.mass);
        if (this.radius != null) {
            job.add("radius", this.radius);
        };
        job.add("period", this.period);
        if (this.semi_major_axis != null) {
            job.add("semi_major_axis", this.semi_major_axis);
        };
        job.add("semi_major_axis", this.semi_major_axis);
        if (this.temperature != null) {
            job.add("temperature", this.temperature);
        };
        job.add("distance_light_year", this.distance_light_year)
            .add("host_star_mass", this.host_star_mass)
            .add("host_star_temperature", this.host_star_temperature);
        
        return job.build();
    }
}
