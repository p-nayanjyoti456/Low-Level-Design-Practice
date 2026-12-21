package controller;

import java.util.List;
import model.*;
import strategy.DispatchStrategy;
import java.util.*;

public class ElevatorController {
    private List<Elevator> elevators;
    private DispatchStrategy dispatchStrategy;
    // private ElevatorRequest elevatorRequest;

    public ElevatorController (List<Elevator>elevators, DispatchStrategy dispatchStrategy){
        this.elevators = elevators;
        this.dispatchStrategy = dispatchStrategy;
    }

    public Elevator findBestElevator(int floor,Direction direction) {
        return dispatchStrategy.findBestElevator(elevators,floor,direction);
    }

    public void setDispatchStrategy(DispatchStrategy dispatchStrategy) {
        this.dispatchStrategy = dispatchStrategy;
    }

   
    public synchronized void handleRequest(ElevatorRequest elevatorRequest) {

        int destinationFloor = elevatorRequest.getFloor();
        Direction destinationDirection = elevatorRequest.getDirection();

        Elevator elevator = findBestElevator(
            destinationFloor,
            destinationDirection
        );

        if (elevator == null) {
            System.out.println("No elevator available for floor " + destinationFloor);
            return;
        }

        System.out.println("Dispatching request for floor " + destinationFloor
            + " (" + destinationDirection + ") to elevator " + elevator.getElevatorId());
        elevator.addDestination(destinationFloor);
    }

}
