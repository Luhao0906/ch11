public class Hero{
	private String name;
	private int Hp, power,maxHp;
	private static int herocount; 
	public Hero(String n, int max, int pr){
		Hp = max;
		name = n;
		power = pr;
		maxHp = max;
		herocount++;
	}
	public String getName(){
		return name;
	}
	public int getHp(){
		return Hp;
	} 
	public int getPower(){
		return power;
	}
	public static int getHeroCount(){
		return herocount;
	}
	public boolean isDefeated(){
		if (Hp==0){
			return true;
		}else
		{
			return false;
		}
	}
	public void takeDamage(int amount){
		Hp-=amount;
		if (Hp<0){
			Hp=0;
		}
	}
	public void heal(int amount){
		if (this.isDefeated()==false){
			Hp+=amount;
		}
		if (Hp>maxHp){
			Hp=maxHp;
		}
	}
	public boolean attack(Hero target) {
    if (this.isDefeated() || target.isDefeated() 
        || this == target) {
        return false;
    } else {
        target.takeDamage(power);
        return true;
    }
}
	public String toString() {
    if (this.isDefeated()) {
        return name + " [DEFEATED]";
    } else {
        return name + " [HP " + Hp + "/" + maxHp + "]";
    }
}
}
