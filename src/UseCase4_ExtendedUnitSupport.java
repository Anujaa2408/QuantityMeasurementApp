public class UseCase4_ExtendedUnitSupport {

    /*
     UC4 - Extended Unit Support

     Added Units:
     - Feet
     - Inch
     - Yard
     - Centimeter

     Base Unit: Feet
    */

    // Enum for units
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CM(0.0328084); // 1 cm = 0.0328084 feet

        private final double toFeet;

        LengthUnit(double toFeet) {
            this.toFeet = toFeet;
        }

        public double toFeet(double value) {
            return value * toFeet;
        }
    }

    // Generic Quantity class
    static class Quantity {
        private double value;
        private LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        public double toFeet() {
            return unit.toFeet(value);
        }

        public boolean equals(Quantity other) {
            return Math.abs(this.toFeet() - other.toFeet()) < 0.0001;
        }
    }

    public static void main(String[] args) {

        Quantity q1 = new Quantity(1, LengthUnit.YARD);
        Quantity q2 = new Quantity(3, LengthUnit.FEET);

        Quantity q3 = new Quantity(30.48, LengthUnit.CM);
        Quantity q4 = new Quantity(1, LengthUnit.FEET);

        System.out.println("Yard vs Feet: " + q1.equals(q2));
        System.out.println("CM vs Feet: " + q3.equals(q4));
    }
}