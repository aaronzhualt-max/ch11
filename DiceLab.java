public class DiceLab {
    public static void main(String[] args) {
        // B1a: Roll two six-sided dice 1000 times and count sums of 7
        Die d1 = new Die();
        Die d2 = new Die();
        int sevenCount = 0;

        for (int i = 0; i < 1000; i++) {
            if (d1.roll() + d2.roll() == 7) {
                sevenCount++;
            }
        }

        double sevenPercent = (sevenCount / 1000.0) * 100;
        System.out.println("B1a - Count of 7s: " + sevenCount + " (" + sevenPercent + "%)");

        // B1b: Roll five Die objects until all five match (Yahtzee)
        Die y1 = new Die();
        Die y2 = new Die();
        Die y3 = new Die();
        Die y4 = new Die();
        Die y5 = new Die();
        int yahtzeeRolls = 1; 

        while (!(y1.matches(y2) && y1.matches(y3) && y1.matches(y4) && y1.matches(y5))) {
            y1.roll();
            y2.roll();
            y3.roll();
            y4.roll();
            y5.roll();
            yahtzeeRolls++;
        }

        System.out.println("B1b - Yahtzee! Value: " + y1.getValue() + ", Rolls taken: " + yahtzeeRolls);

        // B1c: Compare 10,000 trials of d20 >= 15 vs. 2d6 >= 9
        Die d20 = new Die(20);
        Die firstD6 = new Die();
        Die secondD6 = new Die();
        int d20Count = 0;
        int twoD6Count = 0;

        for (int i = 0; i < 10000; i++) {
            if (d20.roll() >= 15) {
                d20Count++;
            }
            if (firstD6.roll() + secondD6.roll() >= 9) {
                twoD6Count++;
            }
        }

        System.out.println("B1c - d20 >= 15 count: " + d20Count + ", 2d6 >= 9 count: " + twoD6Count);
        if (d20Count > twoD6Count) {
            System.out.println("Yes, a d20 roll of 15 or more is more likely than a 2d6 roll totalling 9 or more.");
        } else {
            System.out.println("No, a 2d6 roll totalling 9 or more occurred at least as often as a d20 roll of 15 or more.");
        }
    }
}
