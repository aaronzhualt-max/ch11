public class Elevator {
	private int topFloor;
	private int FloorsTravelled;
	private int CurrentFloor;
	public Elevator(int topFloor) {
		FloorsTravelled = 0;
		this.topFloor = topFloor;
		CurrentFloor = 1;
	}
	
	public String toString() {
		return "Floor " + CurrentFloor + " of " + topFloor;
	}
	
	public boolean goTo(int floor) {
		if (floor >= 1 && floor <= topFloor && CurrentFloor != floor) {
			FloorsTravelled += Math.abs((CurrentFloor - floor));
			CurrentFloor = floor;
			return true;
		} else {
			return false;
		}
	}
	
	public int getCurrentFloor() {
		return CurrentFloor;
	}
	
	public int getFloorsTravelled() {
		return FloorsTravelled;
	}


}
