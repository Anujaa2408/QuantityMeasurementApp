public class UseCase6_AdditionOfLength {

    /*
     UC6 - Addition of Two Length Units

     Example:
     1 feet + 12 inch = 2 feet
    */

    // Enum (same as UC5)
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CM(0.0328084);

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }

        public double fromFeet(double feetValue) {
            return feetValue / toFeetFactor;
        }
    }

    // Quantity class
    static class Quantity {
        private double value;
        private LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        // ADD METHOD (main part of UC6)
        public Quantity add(Quantity other) {

            if (other == null || unit == null || other.unit == null) {
                throw new IllegalArgumentException("Invalid input");
            }

            if (!Double.isFinite(value) || !Double.isFinite(other.value)) {
                throw new IllegalArgumentException("Invalid number");
            }

            // step 1: convert both to feet
            double thisInFeet = unit.toFeet(value);
            double otherInFeet = other.unit.toFeet(other.value);

            // step 2: add
            double sumInFeet = thisInFeet + otherInFeet;

            // step 3: convert to unit of first operand
            double result = unit.fromFeet(sumInFeet);

            return new Quantity(result, unit);
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    public static void main(String[] args) {

        Quantity q1 = new Quantity(1, LengthUnit.FEET);
        Quantity q2 = new Quantity(12, LengthUnit.INCH);

        Quantity result = q1.add(q2);

        System.out.println("Result: " + result);
    }
}