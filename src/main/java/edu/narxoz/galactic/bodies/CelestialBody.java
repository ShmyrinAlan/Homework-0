package edu.narxoz.galactic.bodies;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public abstract class CelestialBody {
    private String name;
    private double x;
    private double y;

    public double distanceTo(CelestialBody other){
        if (Objects.isNull(other)) throw new IllegalArgumentException();
        return Math.sqrt(Math.pow((x+other.x),2) + Math.pow((y+other.y),2));
    }
}
