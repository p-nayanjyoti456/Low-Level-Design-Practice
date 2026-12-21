import java.util.Arrays;
import java.util.List;

import model.*;
import controller.*;
import strategy.*;


public class Main {
    public static void main(String[] args) {

        Elevator e1 = new Elevator(1, 10);
        Elevator e2 = new Elevator(2, 10);
        Elevator e3 = new Elevator(3, 10);

        Thread t1 = new Thread(e1);
        Thread t2 = new Thread(e2);
        Thread t3 = new Thread(e3);

        t1.start();
        t2.start();
        t3.start();

        List<Elevator> elevators = Arrays.asList(e1, e2, e3);

        DispatchStrategy strategy = new SCANDispatchStrategy();

        ElevatorController controller =
            new ElevatorController(elevators, strategy);

        ElevatorRequest request = new ElevatorRequest(
            1,
            5,
            Direction.UP,
            RequestType.PICK_UP
        );

        controller.handleRequest(request);    
    }
}