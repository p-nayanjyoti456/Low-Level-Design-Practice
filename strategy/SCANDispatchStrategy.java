package strategy;

import java.util.List;
import model.*;

import java.util.List;

public class SCANDispatchStrategy implements DispatchStrategy {

    @Override
    public Elevator findBestElevator(
        List<Elevator> elevators,
        int floor,
        Direction direction
    ) {

        Elevator bestElevator = null;
        int minDistance = Integer.MAX_VALUE;

        // First priority: IDLE elevators
        for (Elevator elevator : elevators) {

            if (elevator.getDirection() == Direction.IDLE) {

                int distance = Math.abs(
                    elevator.getCurrFloor() - floor
                );

                if (distance < minDistance) {
                    minDistance = distance;
                    bestElevator = elevator;
                }
            }
        }

        if (bestElevator != null) {
            return bestElevator;
        }

        minDistance = Integer.MAX_VALUE;

        // Second priority: Same direction and floor not passed
        for (Elevator elevator : elevators) {

            if (elevator.getDirection() == direction) {

                boolean canServe =
                    (direction == Direction.UP &&
                     elevator.getCurrFloor() <= floor)
                    ||
                    (direction == Direction.DOWN &&
                     elevator.getCurrFloor() >= floor);

                if (canServe) {

                    int distance = Math.abs(
                        elevator.getCurrFloor() - floor
                    );

                    if (distance < minDistance) {
                        minDistance = distance;
                        bestElevator = elevator;
                    }
                }
            }
        }

        if (bestElevator != null) {
            return bestElevator;
        }

        // Fallback: nearest elevator
        for (Elevator elevator : elevators) {

            int distance = Math.abs(
                elevator.getCurrFloor() - floor
            );

            if (distance < minDistance) {
                minDistance = distance;
                bestElevator = elevator;
            }
        }

        return bestElevator;
    }
}
