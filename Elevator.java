public class Elevator {
    private int topFloor, floorsTravelled, currentFloor = 1;
    public Elevator(int topFloor) {
        this.topFloor = topFloor;
    }
    public int getCurrentFloor() {
        return currentFloor;
    }

    public int getFloorsTravelled() {
        return floorsTravelled;
    }

    public boolean goTo(int floor) {
        if (floor >= 1 && floor <= topFloor && floor != currentFloor) {
            floorsTravelled += Math.abs(floor - currentFloor);
            currentFloor = floor;
            return true;
        }
        return false;
    }

    public String toString() {
        return "Floor " + currentFloor + " of " + topFloor;
    }
}
