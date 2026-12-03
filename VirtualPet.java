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
		hunger-=3;
		if (hunger <= 0) hunger=0; 
		if (hunger >= 10) hunger = 10;
	}
	public void play(){
		if (hunger <= 9){
			hunger += 1;
		}
		if (happiness <= 10){
			happiness += 2;
		}
		if (happiness >= 10) happiness = 10;
	}
	public boolean isHappy(){
		if (happiness>=7 && hunger<=4){
			return true;
		}
		else{
			return false;
		}
			
	}
	public String toString(){
		return "Mochi" + "(" + "hunger:" + hunger + ", " + "happiness:" + happiness + ")";
	}
	
		
}
