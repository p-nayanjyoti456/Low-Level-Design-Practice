package strategy;

import java.util.List;
import model.*;
import java.util.List;

public interface DispatchStrategy {
    Elevator findBestElevator(
        List<Elevator> elevators,
        int floor,
        Direction direction
    );
}
