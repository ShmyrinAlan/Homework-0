package edu.narxoz.galactic.dispatcher;

import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.DroneStatus;
import edu.narxoz.galactic.task.DeliveryTask;
import edu.narxoz.galactic.task.TaskState;

import java.util.Objects;

public class Dispatcher {
    public Result assignTask(DeliveryTask task, Drone drone){
        if (Objects.isNull(task) || Objects.isNull(drone)) return new Result(false, "no task or drone");
        if(drone.getStatus() != DroneStatus.IDLE) return new Result(false, "drone have not status IDLE");
        if(drone.getMaxPayloadKg() <= task.getCargo().weightKg()) return new Result(false, "cargo have too big weight");
        if(task.getState() != TaskState.CREATED) return new Result(false, "task status is not 'created'");

        task.setState(TaskState.ASSIGNED);
        task.setAssignedDrone(drone);
        drone.setStatus(DroneStatus.IN_FLIGHT);
        return new Result(true, "");
    }
    public  Result completeTask(DeliveryTask task){
        if (Objects.isNull(task)) return new Result(false, "task is null");
        if(task.getState() != TaskState.ASSIGNED) return new Result(false, "wrong state");
        if (Objects.isNull(task.getAssignedDrone())) return new Result(false, "drone is null");
        if(task.getAssignedDrone().getStatus() != DroneStatus.IN_FLIGHT) return new Result(false, "drone status is wrong");
        task.setState(TaskState.DONE);
        task.getAssignedDrone().setStatus(DroneStatus.IDLE);
        return new Result(true, "");
    }
}
