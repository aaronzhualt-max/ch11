public class RobotLab {
    public static void main(String[] args) {
        // B2a: Trace verification
        System.out.println("=== B2a ===");
        Robot r = new Robot("Bolt", 2, 3);
        r.forward(4);
        r.turnRight();
        r.forward(3);
        r.turnRight();
        r.turnRight();
        r.turnRight();
        System.out.println(r);
        r.turnLeft();
        r.forward(10);
        Robot s = new Robot("Volt", 0, 0);
        System.out.println(r);
        System.out.println(r.distanceTo(s));
        System.out.println(r.getDistanceTravelled());

        // B2b: 5 x 5 square
        System.out.println("\n=== B2b ===");
        Robot squareBot = new Robot("SquareBot", 0, 0);
        for (int i = 0; i < 4; i++) {
            squareBot.forward(5);
            squareBot.turnRight();
        }
        System.out.println(squareBot);
        System.out.println("Distance travelled: " + squareBot.getDistanceTravelled());

        // B2c: moveTo test
        System.out.println("\n=== B2c ===");
        Robot navBot = new Robot("NavBot", 1, 1);
        Robot home = new Robot("Home", 0, 0);
        moveTo(navBot, -4, 7);
        System.out.println("After moving to (-4, 7): " + navBot);
        moveTo(navBot, 0, 0);
        System.out.println("After moving to (0, 0): " + navBot);
        System.out.println("At home? " + navBot.sameSpot(home));

        // B2d: Outward spiral until distance from (0, 0) > 20
        System.out.println("\n=== B2d ===");
        Robot spiralBot = new Robot("SpiralBot", 0, 0);
        Robot origin = new Robot("Origin", 0, 0);
        int step = 1;
        int moves = 0;
        while (spiralBot.distanceTo(origin) <= 20) {
            spiralBot.forward(step);
            spiralBot.turnRight();
            step++;
            moves++;
        }
        System.out.println("Ended: " + spiralBot);
        System.out.println("Moves made: " + moves);
        System.out.println("Total distance travelled: " + spiralBot.getDistanceTravelled());
    }

    /** Turns r until it faces targetHeading ("N", "E", "S", or "W"). */
    public static void face(Robot r, String targetHeading) {
        while (!r.getHeading().equals(targetHeading)) {
            r.turnRight();
        }
    }

    /** Drives r to (targetX, targetY) from any starting position and heading. */
    public static void moveTo(Robot r, int targetX, int targetY) {
        int dx = targetX - r.getX();
        if (dx > 0) {
            face(r, "E");
            r.forward(dx);
        } else if (dx < 0) {
            face(r, "W");
            r.forward(-dx);
        }

        int dy = targetY - r.getY();
        if (dy > 0) {
            face(r, "N");
            r.forward(dy);
        } else if (dy < 0) {
            face(r, "S");
            r.forward(-dy);
        }
    }
}
