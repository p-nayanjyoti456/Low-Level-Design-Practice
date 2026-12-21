package model;

import model.Direction;
import model.RequestType;

import java.time.LocalDateTime;

public class ElevatorRequest {

    private int requestId;
    private int floor;

    private Direction direction;
    private RequestType requestType;

    private LocalDateTime requestTime;

    public ElevatorRequest(
        int requestId,
        int floor,
        Direction direction,
        RequestType requestType
    ) {
        this.requestId = requestId;
        this.floor = floor;
        this.direction = direction;
        this.requestType = requestType;
        this.requestTime = LocalDateTime.now();
    }

    public int getRequestId() {
        return requestId;
    }

    public int getFloor() {
        return floor;
    }

    public Direction getDirection() {
        return direction;
    }

    public RequestType getRequestType() {
        return requestType;
    }

    public LocalDateTime getRequestTime() {
        return requestTime;
    }
}
