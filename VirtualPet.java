public class VirtualPet {
    private String name;
    private int hunger;
    private int happiness;

    public VirtualPet(String name) {
        this.name = name;
        this.hunger = 5;
        this.happiness = 5;
    }
    
    public VirtualPet(String name, int hunger, int happiness) {
		this.name = name;
		this.hunger = hunger;
		this.happiness = happiness;
	}

    public String toString() {
        return name + " (Hunger: " + hunger + ", Happiness: " + happiness + ")";
    }
    
    public boolean isHappy() {
		if (happiness >= 7 && hunger <= 4) {
			return true;
		} else {
			return false;
		}
	}
	public void feed() {
		hunger -= 3;
		if (hunger < 1) {
			hunger = 0;
		}
	}
	
	public void play() {
		happiness += 2;
		if (happiness > 9) {
			happiness = 10;
		}
		hunger += 1;
		if (hunger > 9) {
			hunger = 10;
		}
	}
	
	public int getHunger() {
		return hunger;
	}
	
	public int getHappiness() {
		return happiness;
	}
	
	public String getName() {
		return name;
	}
}
