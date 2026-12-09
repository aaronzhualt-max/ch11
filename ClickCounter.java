public class ClickCounter {
	private int maxClicks;
	private int totalClicks;
	public ClickCounter(int maxClicks) {
		this.maxClicks = maxClicks;
		this.totalClicks = 0;
	}
	
	public void click() {
		totalClicks += 1;
		if (isFull()) {
			totalClicks = maxClicks;
		}
	}
	
	public int getCount() { return totalClicks; }
	
	public boolean isFull() { 
		if (totalClicks >= maxClicks) {
			return true;
		}
		return false;
	}
	
	public void reset() {
		totalClicks = 0;
	}
	
	public String toString() {
		return "Count: " + totalClicks + "/" + maxClicks;
	}
}
