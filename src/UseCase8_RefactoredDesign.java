public class UseCase8_RefactoredDesign {

    /*
     UC8 - Refactored Design

     - LengthUnit is now standalone
     - Quantity class delegates conversion
    */

    static class Quantity {
        private double value;
        private LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        // Equality check
        public boolean equals(Quantity other) {
            double thisBase = unit.toBase(value);
            double otherBase = other.unit.toBase(other.value);
            return Math.abs(thisBase - otherBase) < 0.0001;
        }

        // Conversion
        public double convertTo(LengthUnit targetUnit) {
            double base = unit.toBase(value);
            return targetUnit.fromBase(base);
        }

        // Addition (with target unit)
        public Quantity add(Quantity other, LengthUnit targetUnit) {
            double sumBase = unit.toBase(value) + other.unit.toBase(other.value);
            double result = targetUnit.fromBase(sumBase);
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

        // Equality
        System.out.println("Equal? " + q1.equals(q2));

        // Conversion
        System.out.println("Feet to Inch: " + q1.convertTo(LengthUnit.INCH));

        // Addition with target
        Quantity result = q1.add(q2, LengthUnit.YARD);
        System.out.println("Addition Result: " + result);
    }
}