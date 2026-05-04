public class UseCase3_GenericQuantity {

    /*
     UC3 - Generic Quantity Class (DRY Principle)

     Preconditions:
     - Two values with units are provided

     Main Flow:
     - Validate inputs
     - Convert to base unit (feet)
     - Compare values

     Postconditions:
     - Return true/false
    */

    // Generic Quantity class
    static class Quantity {
        private double value;
        private String unit;

        // Conversion constants
        private static final double FEET_TO_FEET = 1.0;
        private static final double INCH_TO_FEET = 1.0 / 12.0;

        public Quantity(double value, String unit) {
            this.value = value;
            this.unit = unit;
        }

        // Convert everything to feet
        public double toFeet() {
            if (unit.equalsIgnoreCase("feet")) {
                return value * FEET_TO_FEET;
            } else if (unit.equalsIgnoreCase("inch")) {
                return value * INCH_TO_FEET;
            } else {
                throw new IllegalArgumentException("Invalid unit");
            }
        }

        // Equality check
        public boolean equals(Quantity other) {
            return Math.abs(this.toFeet() - other.toFeet()) < 0.0001;
        }
    }

    public static void main(String[] args) {

        Quantity q1 = new Quantity(1.0, "feet");
        Quantity q2 = new Quantity(12.0, "inch");

        boolean result = q1.equals(q2);

        System.out.println("Are equal? " + result);
    }
}