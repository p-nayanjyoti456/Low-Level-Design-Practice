package model;

import model.Direction;
import model.DoorState;
import model.ElevatorState;
import java.util.TreeSet;

public class Elevator implements Runnable{
    private int elevatorId;
    private int currFloor;

    private Direction direction;
    private ElevatorState elevatorState;
    private DoorState doorState;

    private int capacity;
    private int currentPassangerCount;

    TreeSet<Integer> destinations = new TreeSet<Integer>();

    public Elevator(int elevatorId,int capacity){
        this.elevatorId = elevatorId;
        this.capacity = capacity;

        currFloor = 1;
        direction = Direction.IDLE;
        doorState = DoorState.CLOSED;
        elevatorState = ElevatorState.STOPPED;
        currentPassangerCount = 0;
    }

    public synchronized void addDestination(int floor) {
        if (floor < 1 || floor > 10) {
            throw new IllegalArgumentException("Invalid floor");
        }

        destinations.add(floor);
        System.out.println("Elevator " + elevatorId + " queued floor " + floor);

        // Wake up elevator if it is waiting
        notifyAll();
    }

    public synchronized Integer getNextDestination() {

        if (destinations.isEmpty()) {
            return null;
        }

        // Serve a request for the current floor before looking farther ahead.
        if (destinations.contains(currFloor)) {
            return currFloor;
        }

        if (direction == Direction.UP) {
            Integer nextFloor = destinations.higher(currFloor);

            if (nextFloor != null) {
                return nextFloor;
            }

            // No higher destination, reverse direction
            direction = Direction.DOWN;
            return destinations.lower(currFloor);
        }

        if (direction == Direction.DOWN) {
            Integer nextFloor = destinations.lower(currFloor);

            if (nextFloor != null) {
                return nextFloor;
            }

            // No lower destination, reverse direction
            direction = Direction.UP;
            return destinations.higher(currFloor);
        }

        // Elevator is IDLE
        return destinations.first();
    }

    public synchronized void removeDestination(int floor) {
        destinations.remove(floor);
    }

    
    public synchronized void move() {

        Integer floor = getNextDestination();

        if (floor == null) {
            direction = Direction.IDLE;
            elevatorState = ElevatorState.STOPPED;
            System.out.println("Elevator " + elevatorId + " is idle at floor " + currFloor);
            return;
        }

        if (floor == currFloor) {
            removeDestination(floor);
            System.out.println("Elevator " + elevatorId + " stopped at floor " + currFloor);
            openDoor();
            return;
        }

        closeDoor();
        elevatorState = ElevatorState.MOVING;

        if (floor < currFloor) {
            direction = Direction.DOWN;
            currFloor--;
        } else {
            direction = Direction.UP;
            currFloor++;
        }
        System.out.println("Elevator " + elevatorId + " moving " + direction + " to floor " + currFloor);
    }


    public Direction getDirection(){
        return direction;
    }
    public int getElevatorId() {
        return elevatorId;
    }
    public int getCurrFloor(){
        return currFloor;
    }


    public synchronized void openDoor() {
        doorState = DoorState.OPEN;
        elevatorState = ElevatorState.STOPPED;
        System.out.println("Elevator " + elevatorId + " door opened at floor " + currFloor);
    }

    public synchronized void closeDoor() {
        if (doorState == DoorState.OPEN) {
            System.out.println("Elevator " + elevatorId + " door closed at floor " + currFloor);
        }
        doorState = DoorState.CLOSED;
    }


    @Override
    public void run() {

        while (!Thread.currentThread().isInterrupted()) {

            synchronized (this) {
                while (destinations.isEmpty()) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }

            move();

            if (getDoorState() == DoorState.OPEN) {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                closeDoor();
            } else {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }
    public synchronized DoorState getDoorState() {
        return doorState;
    }
        
}
