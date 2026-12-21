Elevator system

Flow : A client outside the elevator - press the button - elevator comes and reach the destination.

---------------------Functional Requirement----------------------------------------------------
Building management
1. Building has 10 floors and 3 elevators.'
2. Building should support add more floor and add elevator
3. Each Elevator has elevator_id

Elevator requests
1. User Press Up(PICK_UP) from outside
2. User Press Down(PICK_DOWN) from outside
3. User Press floor from inside
4. Reject invalid floor

Elevator management
5. Elevator Controller selects the best elevator for an external request.
6. Support multiple scheduling algorithms using Strategy Pattern:
    - FIFO
    - SCAN (Elevator algorithm)
7. An elevator should maintain:
    - Current floor
    - Current direction (UP, DOWN, IDLE)
    - State (MOVING, STOPPED, MAINTENANCE)
    - Destination floors
    - Current passenger count
8. Elevator should stop at requested floors.
9. Elevator should open and close its doors at each scheduled stop.
10. Elevator should become IDLE when no pending requests remain.
11. The system should support taking an elevator out of service for maintenance.


------------------------------------------------------------------------------------------------

------------------------Non-Functional Requirement--------------------------------------------
1. Performance - less latency
2. extensibility - can add more pattern
3. scalability - can add more elevators


--------------------------------------------------------------------------------------------------------
--------------------------------------------------------------------------------------------------------

1.first write enums
