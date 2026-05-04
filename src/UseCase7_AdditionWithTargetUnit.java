public class UseCase7_AdditionWithTargetUnit {

    /*
     UC7 - Addition with Target Unit

     Example:
     1 feet + 12 inch → in YARD = 0.667 yard
    */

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

    static class Quantity {
        private double value;
        private LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        // UC7 ADD METHOD (with target unit)
        public Quantity add(Quantity other, LengthUnit targetUnit) {

            if (other == null || unit == null || other.unit == null || targetUnit == null) {
                throw new IllegalArgumentException("Invalid input");
            }

            if (!Double.isFinite(value) || !Double.isFinite(other.value)) {
                throw new IllegalArgumentException("Invalid number");
            }

            // step 1: convert both → feet
            double thisFeet = unit.toFeet(value);
            double otherFeet = other.unit.toFeet(other.value);

            // step 2: add
            double sumFeet = thisFeet + otherFeet;

            // step 3: convert → target unit
            double result = targetUnit.fromFeet(sumFeet);

            return new Quantity(result, targetUnit);
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    public static void main(String[] args) {

        Quantity q1 = new Quantity(1, LengthUnit.FEET);
        Quantity q2 = new Quantity(12, LengthUnit.INCH);

        Quantity result = q1.add(q2, LengthUnit.YARD);

        System.out.println("Result: " + result);
    }
}