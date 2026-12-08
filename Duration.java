public class Duration {
	private int hours;
	private int minutes;
	private int seconds;
	private int totalSeconds;
	
	public Duration(int hours, int minutes, int seconds) {
		totalSeconds = seconds + minutes * 60 + hours * 3600;
		minutes += seconds / 60;
		this.seconds += seconds % 60;
		
		hours += minutes / 60;
		this.minutes += minutes % 60;
        
		this.hours += hours;
    }
	
	public Duration(int totalSeconds) {
		hours = totalSeconds / 3600;
		minutes = (totalSeconds - (hours * 3600)) / 60;
		seconds = totalSeconds - (hours * 3600) - (minutes * 60);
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
		return totalSeconds;
	}
	
	public Duration add(Duration other) {
		return new Duration(this.hours + other.hours, this.minutes + other.minutes, this.seconds + other.seconds);
	}
	
	public void increment(int secs) {
		int hoursAdd = secs / 3600;
		int minutesAdd = (secs - (hoursAdd * 3600)) / 60;
		int secondsAdd = (secs - (hoursAdd * 3600)) - (minutesAdd * 60);
		this.hours += hoursAdd;
		this.minutes += minutesAdd;
		this.seconds += secondsAdd;
		this.minutes += this.seconds / 60;
		this.seconds %= 60;
		this.hours += this.minutes / 60;
		this.minutes %= 60;
	}
	
	public boolean equals(Duration other) {
		if (this.hours == other.hours && this.minutes == other.minutes && this.seconds == other.seconds) {
			return true;
		} else {
			return false;
		}
	}
	
	private static String twoDigits(int n) {
		if (n >= 10) {
			return "" + n;
		} else {
			return "0" + n;
		}
	}
	
	public String toString() {
		return hours + ":" + twoDigits(minutes) + ":" + twoDigits(seconds);
	}
}
