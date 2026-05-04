public class UseCase5_UnitConversion {

    /*
     UC5 - Unit-to-Unit Conversion

     Supports:
     - Feet ↔ Inch ↔ Yard ↔ CM

     Base Unit: Feet
    */

    // Enum with conversion to base unit (feet)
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

    // Generic Quantity class
    static class Quantity {
        private double value;
        private LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        // Convert to another unit
        public double convertTo(LengthUnit targetUnit) {

            // validation
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid number");
            }
            if (unit == null || targetUnit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }

            // step 1: convert to base (feet)
            double inFeet = unit.toFeet(value);

            // step 2: convert to target unit
            return targetUnit.fromFeet(inFeet);
        }
    }

    public static void main(String[] args) {

        Quantity q1 = new Quantity(1, LengthUnit.FEET);
        System.out.println("1 Feet to Inch: " + q1.convertTo(LengthUnit.INCH));

        Quantity q2 = new Quantity(1, LengthUnit.YARD);
        System.out.println("1 Yard to Inch: " + q2.convertTo(LengthUnit.INCH));

        Quantity q3 = new Quantity(30.48, LengthUnit.CM);
        System.out.println("30.48 CM to Feet: " + q3.convertTo(LengthUnit.FEET));
    }
}