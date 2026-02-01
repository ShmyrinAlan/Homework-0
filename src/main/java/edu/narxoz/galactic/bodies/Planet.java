package edu.narxoz.galactic.bodies;

import lombok.Getter;

@Getter
public class Planet extends CelestialBody{
    private final String atmosphereType;

    public Planet(String name, double x, double y, String atmosphereType) {
        super(name, x, y);
        this.atmosphereType = atmosphereType;
    }
}
