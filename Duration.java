public class Duration {
	private int hours, minutes, seconds;
	public Duration(int hours, int minutes, int seconds) {
		this.hours = hours;
		this.minutes = minutes;
		this.seconds = seconds;
		convertTime(getTotalSeconds());
	}
	
	public Duration(int totalSeconds) {
		convertTime(totalSeconds);
	}
	
	private void convertTime(int s) {
		hours = s / 3600;
		int rHours = s % 3600;
		minutes = rHours/60;
		seconds = rHours%60;
	}
	
	public int getHours() {
		return hours;
	}
	
	public int getMinutes() {
		return minutes;
	}
	
	public int getSeconds() {
		return seconds;
	}
	
	public int getTotalSeconds() {
		return hours*3600+minutes*60+seconds;
	}
	
	public Duration add(Duration other) {
		int n = getTotalSeconds() + other.getTotalSeconds();
		return new Duration(n);
	}
	
	public void increment(int secs) {
		int n = getTotalSeconds() + secs;
		convertTime(n);
	}
	
	public boolean equals(Duration other) {
		if(getTotalSeconds() == other.getTotalSeconds()) return true;
		else return false;
	}
	
	public String toString() {
		return String.format("%1d:%02d:%02d", hours, minutes, seconds);
	}
	
}
