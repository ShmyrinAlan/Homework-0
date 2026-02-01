package edu.narxoz.galactic;

import edu.narxoz.galactic.bodies.Planet;
import edu.narxoz.galactic.bodies.SpaceStation;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.dispatcher.Result;
import edu.narxoz.galactic.drones.HeavyDrone;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.task.DeliveryTask;

public class Main {
    public static void main(String[] args) {

        Planet mars = new Planet("Mars", 0, 0, "CO2");
        SpaceStation iss = new SpaceStation("ISS", 100, 100, 1);
        Cargo heavyBox = new Cargo(500, "Mining Equipment");

        LightDrone light = new LightDrone("L-1", 100);
        HeavyDrone heavy = new HeavyDrone("H-1", 1000);

        DeliveryTask task = new DeliveryTask(mars, iss, heavyBox);
        Dispatcher dispatcher = new Dispatcher();


        Result r1 = dispatcher.assignTask(task, light);
        System.out.println("Assign Light (500kg): ok=" + r1.ok() + ", reason=" + r1.reason());


        Result r2 = dispatcher.assignTask(task, heavy);
        System.out.println("Assign Heavy (500kg): ok=" + r2.ok());
        System.out.println("Estimated Time: " + task.estimateTime() + " min");
    }
}
