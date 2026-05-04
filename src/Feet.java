public class Feet {

    private double value;

    public Feet(double value) {
        this.value = value;
    }

    public boolean equals(Feet other) {
        return this.value == other.value;
    }
}