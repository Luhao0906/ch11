public class Elevator{
	private int floor;
	private int floortrv;
	private int top;
	public Elevator(int topfl){
		floor = 1;
		floortrv = 0;
		top = topfl;
	}
	public int getCurrentFloor(){
		return floor;
	}
	
	public int getFloorsTravelled(){
		return floortrv;
	}
	
	boolean goTo(int fl){
		if (fl <= top && fl >= 0 && fl != floor){
			floortrv += Math.abs(fl-floor);
			floor = fl;
			return true;
		}
		else
		{
			floor = floor;
			floortrv = floortrv;
			return false;
			
		}
	}
	public String toString(){
		return "Floor" + floor + " of " + top;
	}
}
