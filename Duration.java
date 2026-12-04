public class Duration{
	private int hrs, min, sec,tol;
	public Duration(int hours, int minutes, int seconds){
		sec = seconds%60;
		min = minutes%60 + seconds/60;
		hrs = hours + minutes/60;
	}
	public Duration(int totalSeconds){
		tol = totalSeconds;	
	}
	public int getHours(){
		return hrs;
	} 
	public int getMinutes(){
		return min;
	} 
	public int getSeconds(){
		return sec;
	}
	public int getTotalSeconds(){
		return hrs*3600 + min*60 + sec;
	}
	public Duration add(Duration other){
		sec=(this.sec+other.sec)%60;
		min=(this.min+other.min)+(sec/60);
		hrs=(this.hrs+other.hrs)+(min/60);
		Duration total = new Duration(hrs, min,sec);
		return total;
	}
	public void increment(int secs){
		this.sec = secs%60;
		this.min = this.min%60 + secs/60;
		this.hrs = this.hrs + this.min/60;
		this.tol = this.sec+this.min*60+this.hrs*3600;
	}
	public boolean equals(Duration other){
		if (this.tol==other.tol)	return true;
		else
		{
			return false;
		}
	}
	public String toString(){
		return String.format("%01d;%02d:%02d",this.hrs,this.min,this.sec);
	}
}
