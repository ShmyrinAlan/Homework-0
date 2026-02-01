package edu.narxoz.galactic.task;

import edu.narxoz.galactic.bodies.CelestialBody;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.drones.Drone;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
public class DeliveryTask {
    private final CelestialBody origin;
    private final CelestialBody destination;
    private final Cargo cargo;
    @Setter
    private TaskState state;
    @Setter
    private Drone assignedDrone;

    public DeliveryTask(CelestialBody origin, CelestialBody destination, Cargo cargo) {
        this.origin = origin;
        this.destination = destination;
        this.cargo = cargo;
        state = TaskState.CREATED;
        assignedDrone = null;
    }

    public double estimateTime(){
        if (Objects.isNull(assignedDrone) || assignedDrone.speedKmPerMin() <= 0) throw new IllegalStateException();

        return origin.distanceTo(destination)/assignedDrone.speedKmPerMin();
    }
}
