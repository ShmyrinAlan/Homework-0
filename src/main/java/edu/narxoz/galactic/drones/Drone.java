package edu.narxoz.galactic.drones;


import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Getter
public abstract class Drone {
    private final String id;
    @Setter(value = AccessLevel.PROTECTED)
    private DroneStatus status;
    private final double maxPayloadKg;

    public Drone(String id, double maxPayloadKg) {
        if (maxPayloadKg <= 0) throw new IllegalArgumentException();
        this.id = id;
        this.maxPayloadKg = maxPayloadKg;
        this.status = DroneStatus.IDLE;
    }

    public abstract double speedKmPerMin();
}
