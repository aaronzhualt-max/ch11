public class Hero {
	private String name;
	private int Hp;
	private int power;
	private static int HeroCount;
	private int maxHp;
	public Hero(String name, int maxHp, int power) {
		this.name = name;
		this.Hp = maxHp;
		this.power = power;
		this.maxHp = maxHp;
		this.HeroCount += 1;
		
	}
	
	public String getName() {
		return name;
	}
	
	public int getHp() {
		return Hp;
	}
	
	public int getPower() {
		return power;
	}
	
	public static int getHeroCount() {
		return HeroCount;
	}
	
	public boolean isDefeated() {
		if (Hp <= 0) {
			return true;
		} else {
			return false;
		}
	}
	
	public void takeDamage(int amount) {
		this.Hp -= amount;
		if (Hp <= 0) {
			return;
		}
	}
	
	public void heal(int amount) {
		if (Hp <= 0) {
			return;
		}
		Hp += amount;
		if (Hp > maxHp) {
			Hp = maxHp;
		} 
		
	}
	
	public boolean attack(Hero target) {
		target.Hp -= power;
		if (Hp <= 0 || target.name.equals(name)) {
			target.Hp += power;
			return false;
		}
		return true;
	}
	
	public String toString() {
		if (Hp > 0) {
			return name + " [HP " + Hp + "/" + maxHp + "]";
		}
		return name + " [DEFEATED]";
	}
}
