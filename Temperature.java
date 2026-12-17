public class Temperature {
    private double celsius;

    public Temperature(double celsius) {
        this.celsius = celsius;
    }

    public static Temperature fromFahrenheit(double fahrenheit) {
        return new Temperature((fahrenheit - 32.0) * 5.0 / 9.0);
    }

    public double getCelsius() {
        return celsius;
    }

    public double getFahrenheit() {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public boolean isFreezing() {
        return celsius <= 0.0;
    }

    public boolean warmerThan(Temperature other) {
        return this.celsius > other.celsius;
    }

    public void warm(double deltaCelsius) {
        celsius += deltaCelsius;
    }

    public boolean equals(Temperature other) {
        if (other == null) {
            return false;
        }
        return Math.abs(this.celsius - other.celsius) < 1e-9;
    }

    public String toString() {
        return celsius + " C";
    }
}
