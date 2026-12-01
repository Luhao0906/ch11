public class VirtualPet{
	private String name;
	private int hunger = 5;
	private int happiness = 5;
	VirtualPet(String name){
		hunger = 5;
		happiness = 5;
	}
	VirtualPet(String a, int n, int d){
		name = a;
		hunger = n;
		happiness = d;
	}
	public String getName(){
		return name;
	}
	public int getHunger(){
		return hunger;
	}
	public int getHappiness(){
		return happiness;
	}
	public void feed(){
		if (hunger >= 3) hunger-=3;
		else hunger = hunger;
	}
	public void play(){
		if (hunger <= 9 || happiness <= 8){
			hunger += 1;
			happiness += 2;
		}
	}
		
}
