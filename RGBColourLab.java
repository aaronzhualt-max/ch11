public class RGBColorLab {
    public static void main(String[] args) {
        // B3a: 6-colour gradient from red (255, 0, 0) to blue (0, 0, 255)
        System.out.println("=== B3a ===");
        RGBColor start = new RGBColor(255, 0, 0);
        RGBColor end = new RGBColor(0, 0, 255);
        for (int i = 0; i <= 5; i++) {
            int r = (int) Math.round(start.getRed() + (end.getRed() - start.getRed()) * (i / 5.0));
            int g = (int) Math.round(start.getGreen() + (end.getGreen() - start.getGreen()) * (i / 5.0));
            int b = (int) Math.round(start.getBlue() + (end.getBlue() - start.getBlue()) * (i / 5.0));
            RGBColor stepColor = new RGBColor(r, g, b);
            System.out.println(stepColor.toHex() + "  " + stepColor);
        }

        // B3b: Trace verification
        System.out.println("\n=== B3b ===");
        RGBColor c1 = new RGBColor(200, 100, 300);
        RGBColor c2 = c1;
        RGBColor c3 = new RGBColor(200, 100, 255);
        System.out.println(c1);
        System.out.println(c1 == c3);
        System.out.println(c1.equals(c3));
        c2.brighten(50);
        System.out.println(c1);
        RGBColor c4 = c1.mix(c3);
        System.out.println(c4);
        c4.inverse();
        System.out.println(c4.toHex());
        System.out.println(c1 == c2);

        // B3c: darkest test
        System.out.println("\n=== B3c ===");
        RGBColor teal = new RGBColor(14, 91, 102);
        RGBColor amber = new RGBColor(155, 20, 88);
        RGBColor paper = new RGBColor(242, 243, 241);
        System.out.println("darkest(teal, amber, paper): " + darkest(teal, amber, paper));
        System.out.println("darkest(paper, amber, teal) == teal: " + (darkest(paper, amber, teal) == teal));
    }

    /** Returns whichever of a, b, c has the lowest brightness() (original object, not a copy). */
    public static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c) {
        RGBColor result = a;
        if (b.brightness() < result.brightness()) {
            result = b;
        }
        if (c.brightness() < result.brightness()) {
            result = c;
        }
        return result;
    }
}
